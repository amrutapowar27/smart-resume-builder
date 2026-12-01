package com.example.resume.controller;

import com.example.resume.model.Student;
import com.example.resume.model.JobRequirement;
import com.example.resume.repository.StudentRepository;
import com.example.resume.repository.JobRepository;
import com.example.resume.service.RankingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/admin")
public class AdminController2 {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private RankingService rankingService;

    // ✅ GET STUDENTS
    @GetMapping("/students")
    public List<Student> getAllStudents(
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) String branch,
            @RequestParam(required = false) Double minCgpa) {

        String skillFilter = skill == null ? "" : skill.trim().toLowerCase(Locale.ROOT);
        String branchFilter = branch == null ? "" : branch.trim().toLowerCase(Locale.ROOT);

        return studentRepository.findAll().stream()
                .filter(student -> student.getEmail() == null
                        || !student.getEmail().equalsIgnoreCase("mrunali@gmail.com"))
                .filter(this::hasSavedResume)
                .filter(student -> skillFilter.isEmpty()
                        || (student.getSkills() != null && student.getSkills().stream()
                                .anyMatch(studentSkill -> studentSkill != null
                                        && studentSkill.toLowerCase(Locale.ROOT).contains(skillFilter))))
                .filter(student -> branchFilter.isEmpty()
                        || (student.getBranch() != null
                                && student.getBranch().toLowerCase(Locale.ROOT).contains(branchFilter)))
                .filter(student -> minCgpa == null
                        || (getEffectiveCgpa(student) != null && getEffectiveCgpa(student) >= minCgpa))
                .toList();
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

    private boolean hasSavedResume(Student student) {
        return hasText(student.getPhone())
                || hasText(student.getLinkedin())
                || hasText(student.getGithub())
                || hasText(student.getPortfolio())
                || hasText(student.getLocation())
                || hasText(student.getSummary())
                || hasItems(student.getSkills())
                || hasItems(student.getEducation())
                || hasItems(student.getProjects())
                || hasItems(student.getExperience())
                || hasItems(student.getCertifications())
                || hasItems(student.getAchievements());
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean hasItems(List<?> values) {
        return values != null && !values.isEmpty();
    }

    @GetMapping("/jobs")
    public List<JobRequirement> getAllJobs() {
        return jobRepository.findAll();
    }

    // ✅ CREATE JOB
    @PostMapping("/job")
    public JobRequirement createJob(@RequestBody JobRequirement job) {
        return jobRepository.save(job);
    }

    // ✅ RANK STUDENTS
    @GetMapping("/rank/{jobId}")
    public List<Student> rankStudentsForJob(@PathVariable String jobId) {

        JobRequirement job = jobRepository.findById(jobId).orElse(null);
        if (job == null) return List.of(); // better than null

        List<Student> allStudents = new ArrayList<>(studentRepository.findAll().stream()
                .filter(student -> student.getEmail() == null
                        || !student.getEmail().equalsIgnoreCase("mrunali@gmail.com"))
                .filter(this::hasSavedResume)
                .toList());

        for (Student student : allStudents) {
            double score = rankingService.calculateScore(student, job);
            student.setMatchScore(Math.round(score * 100.0) / 100.0);
            if (student.getCgpa() == null) {
                student.setCgpa(getEffectiveCgpa(student));
            }
        }

        allStudents.sort((s1, s2) ->
                Double.compare(s2.getMatchScore(), s1.getMatchScore()));

        return allStudents;
    }
}
