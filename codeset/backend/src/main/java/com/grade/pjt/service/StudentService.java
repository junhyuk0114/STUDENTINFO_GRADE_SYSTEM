package com.grade.pjt.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.grade.pjt.dao.StudentDAO;
import com.grade.pjt.model.StudentVO;

/**
 * 학생 관련 기능의 처리를 담당하는 Service 클래스입니다.
 *
 * Spring MVC에서 역할을 나누는 방식:
 *   Controller → 요청을 받고 응답을 보내는 역할 (HTTP 통신 담당)
 *   Service    → 실제 처리 로직이 여기에 있습니다. (이 클래스)
 *   DAO        → DB와 직접 소통하는 역할 (SQL 실행 담당)
 *
 * @Service를 붙이면 Spring이 이 클래스를 빈으로 등록해 Controller에서 @Autowired로 가져다 쓸 수 있습니다.
 */
@Service
public class StudentService {

    /** StudentDAO를 주입받아 DB 작업을 위임합니다. */
    @Autowired
    private StudentDAO studentDAO;

    /**
     * 학생 한 명을 등록합니다.
     *
     * DAO에서 반환하는 값은 "몇 개의 행이 삽입됐는지"를 나타내는 숫자입니다.
     * 1이면 성공, 0이면 실패이므로 0보다 크면 true를 반환합니다.
     *
     * @param student 등록할 학생 정보
     * @return 성공하면 true, 실패하면 false
     */
    public boolean registerStudent(StudentVO student) {
        int result = studentDAO.insertStudent(student);
        return result > 0; // 1개 이상 삽입됐으면 성공
    }

    /**
     * DB에 저장된 전체 학생 목록을 가져옵니다.
     *
     * @return 전체 학생 리스트
     */
    public List<StudentVO> getAllStudents() {
        return studentDAO.selectAllStudents();
    }
}
