package com.grade.pjt.dao;

import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.grade.pjt.model.ScoreVO;

/**
 * 성적 데이터를 DB에 저장하거나 꺼내오는 역할만 전담하는 클래스입니다. (DAO = Data Access Object)
 *
 * StudentDAO와 역할이 동일하고, 대상이 scores 테이블이라는 점만 다릅니다.
 * @Repository를 붙이면 Spring이 이 클래스를 자동으로 빈으로 관리합니다.
 */
@Repository
public class ScoreDAO {

    /**
     * JdbcTemplate: SQL을 실행해 주는 Spring 제공 도우미 클래스
     * DB 연결/해제, 예외 처리 등을 자동으로 처리합니다.
     */
    private JdbcTemplate jdbcTemplate;

    /**
     * DB 연결 정보(DataSource)를 받아서 JdbcTemplate을 준비합니다.
     * @Autowired로 Spring이 자동 주입합니다.
     */
    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /**
     * 성적 1건을 scores 테이블에 저장합니다.
     *
     * score_id는 DB의 AUTO_INCREMENT가 알아서 부여하므로, SQL에 직접 넣지 않습니다.
     *
     * @param score 저장할 성적 정보가 담긴 VO 객체
     * @return 실제로 저장된 행의 수 (정상이면 1, 실패면 0)
     */
    public int insertScore(ScoreVO score) {
        // score_id는 DB가 자동 생성하므로 INSERT 컬럼에서 제외
        String sql = "INSERT INTO scores (student_id, subject, score) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                score.getStudentId(),
                score.getSubject(),
                score.getScore());
    }

    /**
     * scores 테이블에 있는 모든 성적을 조회합니다.
     *
     * @return 전체 성적 목록 (ScoreVO 리스트)
     */
    public List<ScoreVO> selectAllScores() {
        String sql = "SELECT * FROM scores";
        // BeanPropertyRowMapper가 ResultSet의 각 행을 ScoreVO 객체로 자동 변환
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<ScoreVO>(ScoreVO.class));
    }
}
