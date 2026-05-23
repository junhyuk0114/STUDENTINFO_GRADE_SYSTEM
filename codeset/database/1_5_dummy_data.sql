-- 테스트를 위한 더미 데이터 삽입 스크립트
-- Checkpoint 1.5: 더미 데이터 작성

-- 1. 학생 데이터 삽입
INSERT INTO students (student_id, name, department, grade) VALUES
('20260001', '홍길동', '컴퓨터공학과', 1),
('20260002', '이순신', '소프트웨어학과', 2),
('20260003', '유관순', '정보통신공학과', 3);

-- 2. 성적 데이터 삽입
-- 홍길동의 성적
INSERT INTO scores (student_id, subject, score) VALUES
('20260001', '자바기초', 90),
('20260001', '데이터베이스', 85),
('20260001', '웹프로그래밍', 95);

-- 이순신의 성적
INSERT INTO scores (student_id, subject, score) VALUES
('20260002', '자바기초', 80),
('20260002', '데이터베이스', 75),
('20260002', '웹프로그래밍', 70);

-- 유관순의 성적
INSERT INTO scores (student_id, subject, score) VALUES
('20260003', '자바기초', 100),
('20260003', '데이터베이스', 95),
('20260003', '웹프로그래밍', 90);
