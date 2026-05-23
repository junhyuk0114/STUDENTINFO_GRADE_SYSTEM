package com.grade.pjt.dao;

import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.grade.pjt.model.ScoreVO;

/**
 * 성적 정보와 DB 간의 상호작용을 담당하는 DAO
 */
@Repository
public class ScoreDAO {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /**
     * 성적 정보를 데이터베이스에 등록합니다.
     */
    public int insertScore(ScoreVO score) {
        String sql = "INSERT INTO scores (student_id, subject, score) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, 
                score.getStudentId(), 
                score.getSubject(), 
                score.getScore());
    }

    /**
     * 전체 성적 목록을 조회합니다.
     */
    public List<ScoreVO> selectAllScores() {
        String sql = "SELECT * FROM scores";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<ScoreVO>(ScoreVO.class));
    }
}
