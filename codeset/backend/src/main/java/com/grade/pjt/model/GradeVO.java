package com.grade.pjt.model;

/**
 * 학생별 성적 요약 정보를 담는 Value Object
 * (총점, 평균, 등급 등을 포함)
 */
public class GradeVO {
    private String studentId;
    private String studentName;
    private int totalScore;
    private double averageScore;
    private String grade; // A, B, C, D, F

    // Default Constructor
    public GradeVO() {}

    // Getters and Setters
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

    @Override
    public String toString() {
        return "GradeVO [studentId=" + studentId + ", studentName=" + studentName + 
               ", totalScore=" + totalScore + ", averageScore=" + averageScore + ", grade=" + grade + "]";
    }
}
