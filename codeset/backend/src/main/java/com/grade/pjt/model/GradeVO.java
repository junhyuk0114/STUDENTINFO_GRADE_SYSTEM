package com.grade.pjt.model;

/**
 * 학생 한 명의 최종 성적 요약(총점, 평균, 등급)을 담는 클래스입니다.
 *
 * StudentVO나 ScoreVO와 달리, 이 클래스는 DB 테이블과 직접 연결되지 않습니다.
 * ScoreService에서 직접 계산을 해서 이 객체에 결과를 담은 뒤 프론트엔드로 보내 줍니다.
 *
 * 등급 기준 (calculateGrade 메서드에서 사용):
 *   A : 평균 90점 이상
 *   B : 평균 80점 이상 ~ 90점 미만
 *   C : 평균 70점 이상 ~ 80점 미만
 *   D : 평균 60점 이상 ~ 70점 미만
 *   F : 평균 60점 미만, 또는 성적이 아예 없는 경우
 */
public class GradeVO {

    /** 학번 */
    private String studentId;

    /** 학생 이름 */
    private String studentName;

    /** 모든 과목의 점수를 더한 총점 */
    private int totalScore;

    /**
     * 총점 ÷ 과목 수 로 계산한 평균
     * 소수점 둘째 자리까지만 표시합니다. (예: 88.67)
     */
    private double averageScore;

    /** 평균에 따라 산출된 최종 등급 ("A", "B", "C", "D", "F") */
    private String grade;

    /**
     * 빈 생성자 - Spring이 이 객체를 JSON으로 변환할 때 필요합니다.
     */
    public GradeVO() {}

    // --- Getter / Setter ---
    // @RestController가 이 객체를 JSON으로 응답할 때 Getter를 통해 값을 읽어 갑니다.

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }

    public double getAverageScore() { return averageScore; }
    public void setAverageScore(double averageScore) { this.averageScore = averageScore; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    /** System.out.println(grade) 했을 때 보기 좋게 출력되도록 */
    @Override
    public String toString() {
        return "GradeVO [studentId=" + studentId + ", studentName=" + studentName
                + ", totalScore=" + totalScore + ", averageScore=" + averageScore
                + ", grade=" + grade + "]";
    }
}
