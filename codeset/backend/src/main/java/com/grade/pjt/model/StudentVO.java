package com.grade.pjt.model;

/**
 * 학생 한 명의 정보를 담는 그릇 역할을 하는 클래스입니다. (VO = Value Object)
 *
 * 프론트엔드에서 학생 등록 버튼을 누르면:
 *   1. JSON 데이터가 서버로 전달됩니다.
 *   2. Spring이 JSON을 자동으로 이 객체에 담아 줍니다. (@RequestBody)
 *
 * DB에서 학생 목록을 조회할 때는:
 *   1. SQL 결과의 각 행(row)을 이 객체 하나하나에 자동으로 채워 줍니다. (BeanPropertyRowMapper)
 *   2. DB 컬럼명 student_id → 자바 변수명 studentId 로 자동 변환됩니다. (카멜케이스 규칙)
 */
public class StudentVO {

    // DB의 students 테이블에 있는 컬럼과 이름을 맞춰 놓았습니다.

    /** 학번 - DB에서 Primary Key로 사용 (예: "2024001") */
    private String studentId;

    /** 학생 이름 */
    private String name;

    /** 소속 학과 (예: "컴퓨터공학과") */
    private String department;

    /** 학년 (1 ~ 4) */
    private int grade;

    /**
     * 빈 생성자 (기본 생성자)
     * Spring이 JSON → 객체 변환이나 DB 결과 매핑을 할 때 내부적으로 이 생성자를 사용합니다.
     * 직접 호출하지 않아도 자동으로 필요합니다.
     */
    public StudentVO() {}

    /**
     * 직접 학생 객체를 만들고 싶을 때 쓰는 생성자
     */
    public StudentVO(String studentId, String name, String department, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    // --- Getter / Setter ---
    // Spring이 JSON으로 변환하거나, DB 결과를 읽을 때 아래 메서드들을 사용합니다.
    // 필드를 private으로 막고 Getter/Setter만 열어두는 것이 객체지향의 캡슐화 원칙입니다.

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }

    /** System.out.println(student) 했을 때 보기 좋게 출력되도록 */
    @Override
    public String toString() {
        return "StudentVO [studentId=" + studentId + ", name=" + name
                + ", department=" + department + ", grade=" + grade + "]";
    }
}
