package com.example.resume.model;

public class Education {

    private String degree;
    private String college;
    private String year;
    private Double cgpa;

    public Education() {}

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
}