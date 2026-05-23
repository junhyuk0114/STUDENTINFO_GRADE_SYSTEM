-- 학생 정보를 저장하는 테이블 스키마
-- Checkpoint 1.3: students 테이블 설계

CREATE TABLE IF NOT EXISTS students (
    student_id VARCHAR(20) NOT NULL COMMENT '학번 (Primary Key)',
    name VARCHAR(50) NOT NULL COMMENT '학생 이름',
    department VARCHAR(50) COMMENT '학과',
    grade INT COMMENT '학년',
    PRIMARY KEY (student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
