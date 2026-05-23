package com.grade.pjt.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.grade.pjt.model.StudentVO;
import com.grade.pjt.service.StudentService;

/**
 * 학생 관련 API 요청을 처리하는 Controller
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 학생 등록 API
     * POST /student/register
     */
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String registerStudent(@RequestBody StudentVO student) {
        boolean isSuccess = studentService.registerStudent(student);
        if (isSuccess) {
            return "SUCCESS";
        } else {
            return "FAIL";
        }
    }

    /**
     * 학생 목록 조회 API
     * GET /student/list
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public List<StudentVO> getStudentList() {
        return studentService.getAllStudents();
    }
}
