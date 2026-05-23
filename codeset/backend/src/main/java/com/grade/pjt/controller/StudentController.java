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
 * 학생 관련 HTTP 요청을 받아서 응답을 돌려주는 Controller 클래스입니다.
 *
 * @RestController를 붙이면 두 가지 일을 한 번에 합니다:
 *   1. @Controller: Spring이 이 클래스를 요청 처리기로 인식합니다.
 *   2. @ResponseBody: 반환값을 HTML 페이지가 아닌 JSON/텍스트 그대로 응답 바디에 씁니다.
 *
 * @RequestMapping("/student"): 이 클래스의 모든 메서드 URL 앞에 "/student"가 붙습니다.
 *
 * 제공하는 API:
 *   POST /student/register  → 학생 등록
 *   GET  /student/list      → 전체 학생 조회
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    /** 비즈니스 로직은 StudentService에 위임합니다. */
    @Autowired
    private StudentService studentService;

    /**
     * 학생을 새로 등록하는 API입니다.
     *
     * 프론트엔드에서 fetch("/student/register", { method: "POST", body: JSON })을 호출하면
     * 이 메서드가 실행됩니다.
     *
     * @RequestBody: fetch의 body에 담긴 JSON 문자열을 자동으로 StudentVO 객체로 변환합니다.
     *
     * @param student 프론트엔드에서 전달한 학생 정보 (학번, 이름, 학과, 학년)
     * @return 등록 성공 시 "SUCCESS", 실패 시 "FAIL"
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
     * 전체 학생 목록을 조회하는 API입니다.
     *
     * List<StudentVO>를 반환하면 Spring이 자동으로 JSON 배열로 변환해서 응답합니다.
     * 예) [{"studentId":"2024001","name":"홍길동",...}, ...]
     *
     * @return DB에 저장된 전체 학생 목록
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public List<StudentVO> getStudentList() {
        return studentService.getAllStudents();
    }
}
