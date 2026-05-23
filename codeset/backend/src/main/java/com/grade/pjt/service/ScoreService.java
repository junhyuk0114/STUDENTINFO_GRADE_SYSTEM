package com.grade.pjt.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.grade.pjt.dao.ScoreDAO;
import com.grade.pjt.dao.StudentDAO;
import com.grade.pjt.model.GradeVO;
import com.grade.pjt.model.ScoreVO;
import com.grade.pjt.model.StudentVO;

/**
 * 성적 관련 비즈니스 로직을 처리하는 Service
 */
@Service
public class ScoreService {

    @Autowired
    private ScoreDAO scoreDAO;

    @Autowired
    private StudentDAO studentDAO;

    /**
     * 성적 정보를 등록합니다.
     */
    public boolean registerScore(ScoreVO score) {
        int result = scoreDAO.insertScore(score);
        return result > 0;
    }

    /**
     * 전체 성적 목록을 가져옵니다.
     */
    public List<ScoreVO> getAllScores() {
        return scoreDAO.selectAllScores();
    }

    /**
     * 모든 학생의 성적 요약(총점, 평균) 목록을 가져옵니다.
     */
    public List<GradeVO> getAllStudentGrades() {
        List<StudentVO> students = studentDAO.selectAllStudents();
        List<ScoreVO> scores = scoreDAO.selectAllScores();
        
        List<GradeVO> grades = new ArrayList<>();

        // 학번별로 성적 그룹화
        Map<String, List<ScoreVO>> scoreMap = scores.stream()
                .collect(Collectors.groupingBy(ScoreVO::getStudentId));

        for (StudentVO student : students) {
            GradeVO gradeVO = new GradeVO();
            gradeVO.setStudentId(student.getStudentId());
            gradeVO.setStudentName(student.getName());

            List<ScoreVO> studentScores = scoreMap.get(student.getStudentId());
            if (studentScores != null && !studentScores.isEmpty()) {
                int total = studentScores.stream().mapToInt(ScoreVO::getScore).sum();
                double avg = (double) total / studentScores.size();
                
                gradeVO.setTotalScore(total);
                gradeVO.setAverageScore(Math.round(avg * 100.0) / 100.0); // 소수점 둘째자리까지
                gradeVO.setGrade(calculateGrade(avg));
            } else {
                gradeVO.setTotalScore(0);
                gradeVO.setAverageScore(0.0);
                gradeVO.setGrade("F");
            }
            grades.add(gradeVO);
        }

        return grades;
    }

    /**
     * 평균 점수에 따른 등급 산출 (A~F)
     */
    private String calculateGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }
}
