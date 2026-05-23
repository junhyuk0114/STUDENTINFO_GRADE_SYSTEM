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
 * 성적 관련 기능의 처리를 담당하는 Service 클래스입니다.
 *
 * 이 클래스에서 가장 중요한 메서드는 getAllStudentGrades()입니다.
 * 학생 목록과 성적 목록을 각각 DB에서 가져온 뒤,
 * 직접 총점·평균을 계산하고 등급을 산출하는 핵심 비즈니스 로직이 여기에 있습니다.
 */
@Service
public class ScoreService {

    /** 성적 DB 접근 객체 */
    @Autowired
    private ScoreDAO scoreDAO;

    /**
     * 학생 DB 접근 객체
     * 성적 요약 계산 시 전체 학생 목록을 가져오기 위해 함께 사용합니다.
     */
    @Autowired
    private StudentDAO studentDAO;

    /**
     * 성적 한 건을 등록합니다.
     *
     * @param score 등록할 성적 정보
     * @return 성공하면 true, 실패하면 false
     */
    public boolean registerScore(ScoreVO score) {
        int result = scoreDAO.insertScore(score);
        return result > 0;
    }

    /**
     * DB에 저장된 전체 성적 목록을 가져옵니다.
     *
     * @return 전체 성적 리스트
     */
    public List<ScoreVO> getAllScores() {
        return scoreDAO.selectAllScores();
    }

    /**
     * 모든 학생의 성적 요약(총점, 평균, 등급)을 계산해서 반환합니다.
     *
     * 처리 순서:
     *   1. DB에서 전체 학생 목록과 전체 성적 목록을 가져옵니다.
     *   2. Java Stream의 groupingBy를 사용해 성적을 학번별로 묶습니다.
     *      (예: "2024001" → [국어 90점, 영어 85점, 수학 78점])
     *   3. 각 학생마다 해당 학번의 성적 묶음을 찾아 총점과 평균을 계산합니다.
     *   4. 평균으로 등급을 결정하고, 결과를 GradeVO에 담아 리스트로 반환합니다.
     *
     * @return 학생별 성적 요약 리스트
     */
    public List<GradeVO> getAllStudentGrades() {
        List<StudentVO> students = studentDAO.selectAllStudents();
        List<ScoreVO> scores = scoreDAO.selectAllScores();

        List<GradeVO> grades = new ArrayList<>();

        // groupingBy: 성적 리스트를 학번(studentId) 기준으로 Map 형태로 그룹화합니다.
        // 결과 형태: { "2024001" -> [ScoreVO, ScoreVO, ...], "2024002" -> [...] }
        Map<String, List<ScoreVO>> scoreMap = scores.stream()
                .collect(Collectors.groupingBy(ScoreVO::getStudentId));

        for (StudentVO student : students) {
            GradeVO gradeVO = new GradeVO();
            gradeVO.setStudentId(student.getStudentId());
            gradeVO.setStudentName(student.getName());

            // 현재 학생의 학번으로 성적 묶음을 찾습니다.
            List<ScoreVO> studentScores = scoreMap.get(student.getStudentId());

            if (studentScores != null && !studentScores.isEmpty()) {
                // Stream의 mapToInt + sum()으로 모든 과목 점수를 더해 총점을 구합니다.
                int total = studentScores.stream().mapToInt(ScoreVO::getScore).sum();
                double avg = (double) total / studentScores.size();

                gradeVO.setTotalScore(total);
                // 평균을 소수점 둘째 자리까지만 표시 (예: 84.666... → 84.67)
                gradeVO.setAverageScore(Math.round(avg * 100.0) / 100.0);
                gradeVO.setGrade(calculateGrade(avg));
            } else {
                // 성적이 한 건도 없는 학생은 총점 0, 평균 0.0, 등급 F로 처리합니다.
                gradeVO.setTotalScore(0);
                gradeVO.setAverageScore(0.0);
                gradeVO.setGrade("F");
            }
            grades.add(gradeVO);
        }

        return grades;
    }

    /**
     * 평균 점수를 받아서 등급 문자열을 반환합니다.
     *
     * 등급 기준:
     *   A : 90점 이상
     *   B : 80점 이상 ~ 90점 미만
     *   C : 70점 이상 ~ 80점 미만
     *   D : 60점 이상 ~ 70점 미만
     *   F : 60점 미만
     *
     * @param avg 계산된 평균 점수
     * @return 등급 문자열 ("A", "B", "C", "D", "F" 중 하나)
     */
    private String calculateGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }
}
