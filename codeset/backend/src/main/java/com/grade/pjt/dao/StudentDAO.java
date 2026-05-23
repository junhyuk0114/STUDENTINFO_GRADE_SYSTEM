package com.grade.pjt.dao;

import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.grade.pjt.model.StudentVO;

/**
 * 학생 데이터를 DB에 저장하거나 꺼내오는 역할만 전담하는 클래스입니다. (DAO = Data Access Object)
 *
 * "학생 등록해줘", "학생 목록 줘" 같은 요청을 받아서 SQL을 실행하는 것이 이 클래스의 전부입니다.
 * 비즈니스 로직(예: 점수 계산)은 절대 여기에 넣지 않습니다. → Service 클래스에서 처리합니다.
 *
 * @Repository 어노테이션을 붙이면 Spring이 이 클래스를 자동으로 빈으로 등록해 줍니다.
 * (Service에서 @Autowired로 가져다 쓸 수 있게 됩니다.)
 */
@Repository
public class StudentDAO {

    /**
     * JdbcTemplate: SQL을 실행해 주는 Spring 제공 도우미 클래스
     * 원래 JDBC를 쓰면 Connection 열기, Statement 만들기, 닫기 등을 직접 해야 하는데,
     * JdbcTemplate이 그 귀찮은 과정을 대신 처리해 줍니다.
     */
    private JdbcTemplate jdbcTemplate;

    /**
     * DB 연결 정보(DataSource)를 받아서 JdbcTemplate을 준비합니다.
     * DataSource는 applicationContext.xml에 설정한 DB 접속 정보 빈입니다.
     * @Autowired로 Spring이 자동으로 주입해 줍니다.
     */
    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /**
     * 학생 1명을 students 테이블에 저장합니다.
     *
     * SQL의 ?는 뒤에 나오는 값으로 순서대로 채워집니다.
     * (? 방식을 쓰면 SQL Injection 공격을 막을 수 있습니다.)
     *
     * @param student 저장할 학생 정보가 담긴 VO 객체
     * @return 실제로 저장된 행의 수 (정상이면 1, 실패면 0)
     */
    public int insertStudent(StudentVO student) {
        // ? 파라미터를 사용해 SQL Injection을 방지하는 PreparedStatement 방식
        String sql = "INSERT INTO students (student_id, name, department, grade) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                student.getStudentId(),
                student.getName(),
                student.getDepartment(),
                student.getGrade());
    }

    /**
     * students 테이블에 있는 모든 학생을 조회합니다.
     *
     * BeanPropertyRowMapper는 쿼리 결과의 각 행(row)을 StudentVO 객체로 자동 변환합니다.
     * (컬럼명 student_id → 필드명 studentId 처럼 언더스코어→카멜케이스 자동 변환)
     *
     * @return 전체 학생 목록 (StudentVO 리스트)
     */
    public List<StudentVO> selectAllStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<StudentVO>(StudentVO.class));
    }
}
