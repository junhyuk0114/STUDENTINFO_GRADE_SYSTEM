package com.grade.pjt.model;

/**
 * 성적 정보를 담는 Value Object (VO)
 */
public class ScoreVO {
    private int scoreId;
    private String studentId;
    private String subject;
    private int score;

    // Default Constructor
    public ScoreVO() {}

    // Constructor with fields
    public ScoreVO(String studentId, String subject, int score) {
        this.studentId = studentId;
        this.subject = subject;
        this.score = score;
    }

    // Getters and Setters
    public int getScoreId() { return scoreId; }
    public void setScoreId(int scoreId) { this.scoreId = scoreId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    @Override
    public String toString() {
        return "ScoreVO [scoreId=" + scoreId + ", studentId=" + studentId + ", subject=" + subject + ", score=" + score + "]";
    }
}
