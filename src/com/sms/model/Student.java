package com.sms.model;

public class Student {
    private String name;
    private String rollNo;
    private String department;
    private double marks;

    public Student(String name, String rollNo, String department, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }
}