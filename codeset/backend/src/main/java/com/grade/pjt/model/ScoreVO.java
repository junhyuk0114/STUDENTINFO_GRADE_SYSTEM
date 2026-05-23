package com.grade.pjt.model;

/**
 * 성적 하나를 담는 그릇 역할을 하는 클래스입니다. (VO = Value Object)
 *
 * 예를 들어 "학번 2024001번 홍길동이 자바프로그래밍 과목에서 95점을 받았다"는
 * 정보 하나가 이 객체 하나에 담깁니다.
 *
 * DB scores 테이블의 컬럼 구조와 동일하게 설계되어 있어서,
 * BeanPropertyRowMapper가 조회 결과를 자동으로 이 객체에 채워 줍니다.
 */
public class ScoreVO {

    /**
     * 성적 고유번호
     * DB에서 INSERT할 때 AUTO_INCREMENT로 자동 생성됩니다.
     * 우리가 직접 값을 넣지 않아도 됩니다.
     */
    private int scoreId;

    /**
     * 어떤 학생의 성적인지 나타내는 학번
     * DB에서 students 테이블의 student_id를 참조하는 Foreign Key입니다.
     */
    private String studentId;

    /** 과목명 (예: "자바프로그래밍", "데이터베이스") */
    private String subject;

    /** 해당 과목의 점수 (0 ~ 100점) */
    private int score;

    /**
     * 빈 생성자 - Spring이 JSON 파싱이나 DB 매핑 시 내부적으로 사용합니다.
     */
    public ScoreVO() {}

    /**
     * scoreId는 DB가 알아서 만들어 주므로, 나머지 3개 값으로 객체를 만드는 생성자
     */
    public ScoreVO(String studentId, String subject, int score) {
        this.studentId = studentId;
        this.subject = subject;
        this.score = score;
    }

    // --- Getter / Setter ---

    public int getScoreId() { return scoreId; }
    public void setScoreId(int scoreId) { this.scoreId = scoreId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    /** System.out.println(score) 했을 때 보기 좋게 출력되도록 */
    @Override
    public String toString() {
        return "ScoreVO [scoreId=" + scoreId + ", studentId=" + studentId
                + ", subject=" + subject + ", score=" + score + "]";
    }
}
