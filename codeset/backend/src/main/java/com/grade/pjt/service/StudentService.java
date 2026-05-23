package com.grade.pjt.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.grade.pjt.dao.StudentDAO;
import com.grade.pjt.model.StudentVO;

/**
 * 학생 관련 비즈니스 로직을 처리하는 Service
 */
@Service
public class StudentService {

    @Autowired
    private StudentDAO studentDAO;

    /**
     * 학생 정보를 등록합니다.
     */
    public boolean registerStudent(StudentVO student) {
        int result = studentDAO.insertStudent(student);
        return result > 0;
    }

    /**
     * 전체 학생 목록을 가져옵니다.
     */
    public List<StudentVO> getAllStudents() {
        return studentDAO.selectAllStudents();
    }
}
