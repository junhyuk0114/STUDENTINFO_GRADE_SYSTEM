package com.grade.pjt.model;

/**
 * 학생 정보를 담는 Value Object (VO)
 */
public class StudentVO {
    private String studentId;
    private String name;
    private String department;
    private int grade;

    // Default Constructor
    public StudentVO() {}

    // Constructor with fields
    public StudentVO(String studentId, String name, String department, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "StudentVO [studentId=" + studentId + ", name=" + name + ", department=" + department + ", grade=" + grade + "]";
    }
}
