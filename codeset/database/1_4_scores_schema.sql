-- 성적 정보를 저장하는 테이블 스키마
-- Checkpoint 1.4: scores 테이블 설계

CREATE TABLE IF NOT EXISTS scores (
    score_id INT AUTO_INCREMENT COMMENT '성적 고유 번호 (PK)',
    student_id VARCHAR(20) NOT NULL COMMENT '학번 (FK)',
    subject VARCHAR(50) NOT NULL COMMENT '과목명',
    score INT NOT NULL DEFAULT 0 COMMENT '점수',
    PRIMARY KEY (score_id),
    CONSTRAINT fk_student_id FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
