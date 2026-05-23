-- 학생 성적 관리 시스템 초기 스키마

CREATE TABLE IF NOT EXISTS students (
    student_id VARCHAR(20) NOT NULL COMMENT '학번 (Primary Key)',
    name VARCHAR(50) NOT NULL COMMENT '학생 이름',
    department VARCHAR(50) COMMENT '학과',
    grade INT COMMENT '학년',
    PRIMARY KEY (student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS scores (
    score_id INT AUTO_INCREMENT COMMENT '성적 고유 번호 (PK)',
    student_id VARCHAR(20) NOT NULL COMMENT '학번 (FK)',
    subject VARCHAR(50) NOT NULL COMMENT '과목명',
    score INT NOT NULL DEFAULT 0 COMMENT '점수',
    PRIMARY KEY (score_id),
    CONSTRAINT fk_student_id FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
