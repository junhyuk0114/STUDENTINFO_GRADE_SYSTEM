package com.grade.pjt.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.grade.pjt.model.GradeVO;
import com.grade.pjt.model.ScoreVO;
import com.grade.pjt.service.ScoreService;

/**
 * 성적 관련 API 요청을 처리하는 Controller
 */
@RestController
@RequestMapping("/score")
public class StudentScoreController {

    @Autowired
    private ScoreService scoreService;

    /**
     * 성적 등록 API
     * POST /score/register
     */
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String registerScore(@RequestBody ScoreVO score) {
        boolean isSuccess = scoreService.registerScore(score);
        if (isSuccess) {
            return "SUCCESS";
        } else {
            return "FAIL";
        }
    }

    /**
     * 성적 목록 조회 API
     * GET /score/list
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public List<ScoreVO> getScoreList() {
        return scoreService.getAllScores();
    }

    /**
     * 학생별 성적 요약 조회 API (총점, 평균, 등급)
     * GET /score/grades
     */
    @RequestMapping(value = "/grades", method = RequestMethod.GET)
    public List<GradeVO> getStudentGrades() {
        return scoreService.getAllStudentGrades();
    }
}
