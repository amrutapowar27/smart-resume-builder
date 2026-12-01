package com.example.resume.service;

import com.example.resume.model.Student;
import com.example.resume.model.JobRequirement; // make sure this exists

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

@Service
public class RankingService {

    // 60% Skill + 40% CGPA
    public double calculateScore(Student student, JobRequirement job) {

        double skillScore = calculateSkillScore(
                student.getSkills(), job.getRequiredSkills());

        double cgpaScore = calculateCgpaScore(
                getEffectiveCgpa(student), job.getMinCgpa());

        return (skillScore * 0.6) + (cgpaScore * 0.4);
    }

    private Double getEffectiveCgpa(Student student) {
        if (student.getCgpa() != null) {
            return student.getCgpa();
        }
        if (student.getEducation() != null
                && !student.getEducation().isEmpty()
                && student.getEducation().get(0).getCgpa() != null) {
            return student.getEducation().get(0).getCgpa();
        }
        return null;
    }

    // Skill matching
    private double calculateSkillScore(List<String> studentSkills, List<String> requiredSkills) {

        if (requiredSkills == null || requiredSkills.isEmpty()) return 100.0;
        if (studentSkills == null || studentSkills.isEmpty()) return 0.0;

        List<String> cleanRequiredSkills = requiredSkills.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(skill -> !skill.isEmpty())
                .toList();

        List<String> cleanStudentSkills = studentSkills.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(skill -> !skill.isEmpty())
                .toList();

        if (cleanRequiredSkills.isEmpty()) return 100.0;
        if (cleanStudentSkills.isEmpty()) return 0.0;

        long matchCount = cleanRequiredSkills.stream()
                .filter(req -> cleanStudentSkills.stream()
                        .anyMatch(skill -> skill.equalsIgnoreCase(req)))
                .count();

        return ((double) matchCount / cleanRequiredSkills.size()) * 100.0;
    }

    // CGPA matching
    private double calculateCgpaScore(Double studentCgpa, Double requiredCgpa) {

        if (requiredCgpa == null || requiredCgpa == 0) return 100.0;
        if (studentCgpa == null) return 0.0;

        if (studentCgpa >= requiredCgpa) return 100.0;

        return (studentCgpa / requiredCgpa) * 100.0;
    }
}
