package com.grade.pjt.dao;

import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.grade.pjt.model.StudentVO;

/**
 * 학생 정보와 DB 간의 상호작용을 담당하는 DAO
 */
@Repository
public class StudentDAO {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /**
     * 학생 정보를 데이터베이스에 등록합니다.
     */
    public int insertStudent(StudentVO student) {
        String sql = "INSERT INTO students (student_id, name, department, grade) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, 
                student.getStudentId(), 
                student.getName(), 
                student.getDepartment(), 
                student.getGrade());
    }

    /**
     * 전체 학생 목록을 조회합니다.
     */
    public List<StudentVO> selectAllStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<StudentVO>(StudentVO.class));
    }
}
