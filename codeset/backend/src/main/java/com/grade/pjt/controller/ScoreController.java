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
 * 성적 관련 HTTP 요청을 받아서 응답을 돌려주는 Controller 클래스입니다.
 *
 * @RestController + @RequestMapping("/score")로,
 * /score로 시작하는 모든 요청을 이 클래스에서 처리합니다.
 *
 * 제공하는 API:
 *   POST /score/register  → 성적 등록
 *   GET  /score/list      → 전체 성적 조회
 *   GET  /score/grades    → 학생별 성적 요약 조회 (총점, 평균, 등급) ← 핵심 기능
 */
@RestController
@RequestMapping("/score")
public class StudentScoreController {

    /** 비즈니스 로직은 ScoreService에 위임합니다. */
    @Autowired
    private ScoreService scoreService;

    /**
     * 성적을 새로 등록하는 API입니다.
     *
     * 프론트엔드에서 fetch("/score/register", { method: "POST", body: JSON })을 호출하면
     * 이 메서드가 실행됩니다.
     *
     * @param score 프론트엔드에서 전달한 성적 정보 (학번, 과목명, 점수)
     * @return 등록 성공 시 "SUCCESS", 실패 시 "FAIL"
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
     * 전체 성적 목록을 조회하는 API입니다.
     *
     * @return DB에 저장된 전체 성적 목록
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public List<ScoreVO> getScoreList() {
        return scoreService.getAllScores();
    }

    /**
     * 학생별 성적 요약을 조회하는 API입니다. (이 프로젝트의 핵심 기능)
     *
     * 프론트엔드의 "성적 조회" 버튼이 이 API를 호출합니다.
     * 응답 예시:
     * [
     *   { "studentId": "2024001", "studentName": "홍길동",
     *     "totalScore": 253, "averageScore": 84.33, "grade": "B" },
     *   ...
     * ]
     *
     * @return 전체 학생의 총점, 평균, 등급이 담긴 GradeVO 리스트
     */
    @RequestMapping(value = "/grades", method = RequestMethod.GET)
    public List<GradeVO> getStudentGrades() {
        return scoreService.getAllStudentGrades();
    }
}
