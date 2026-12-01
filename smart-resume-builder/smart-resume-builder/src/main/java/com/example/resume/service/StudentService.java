package com.example.resume.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;

import java.util.*;

import com.example.resume.model.Education;
import com.example.resume.model.Student;
import com.example.resume.dto.ResumeDTO;
import com.example.resume.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ai.service.url:http://localhost:8000}")
    private String aiServiceUrl;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ✅ Save Profile
    public Student saveProfile(Student student) {
        return studentRepository.save(student);
    }

    // ✅ Get Profile by ID
    public Optional<Student> getProfile(String id) {
        return studentRepository.findById(id);
    }

    // ✅ Get Profile by Email
    public Optional<Student> getByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    // ✅ Delete Profile
    public void deleteProfile(String id) {
        studentRepository.deleteById(id);
    }

    // ✅ Update Profile (FIXED - create if not exists)
    public Student updateProfile(String email, Student updatedStudent) {

        Optional<Student> optionalStudent = studentRepository.findByEmail(email);

        Student student;

        if (optionalStudent.isPresent()) {
            student = optionalStudent.get();
        } else {
            student = new Student(); // ✅ create new if not exists
            student.setEmail(email);
        }

        student.setFullName(firstText(updatedStudent.getFullName(), student.getFullName()));
        student.setPhone(firstText(updatedStudent.getPhone(), student.getPhone()));
        student.setLinkedin(firstText(updatedStudent.getLinkedin(), student.getLinkedin()));
        student.setGithub(firstText(updatedStudent.getGithub(), student.getGithub()));
        student.setPortfolio(firstText(updatedStudent.getPortfolio(), student.getPortfolio()));
        student.setLocation(firstText(updatedStudent.getLocation(), student.getLocation()));
        student.setBranch(firstText(updatedStudent.getBranch(), student.getBranch()));
        student.setCgpa(firstNumber(updatedStudent.getCgpa(), extractCgpa(updatedStudent.getEducation()), student.getCgpa()));
        student.setSummary(firstText(updatedStudent.getSummary(), student.getSummary()));
        student.setSkills(updatedStudent.getSkills());
        student.setEducation(updatedStudent.getEducation());
        student.setProjects(updatedStudent.getProjects());
        student.setExperience(updatedStudent.getExperience());
        student.setCertifications(updatedStudent.getCertifications());
        student.setAchievements(updatedStudent.getAchievements());

        return studentRepository.save(student);
    }

    private String firstText(String preferred, String fallback) {
        return preferred != null && !preferred.trim().isEmpty() ? preferred : fallback;
    }

    private Double firstNumber(Double... values) {
        for (Double value : values) {
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private Double extractCgpa(List<Education> education) {
        if (education == null || education.isEmpty()) {
            return null;
        }
        return education.get(0).getCgpa();
    }

    // ✅ Get Resume (FIXED - no crash)
    public ResumeDTO getResumeByEmail(String email) {

        Optional<Student> optional = studentRepository.findByEmail(email);

        if (optional.isEmpty()) {
            return new ResumeDTO(); // ✅ return empty instead of error
        }

        Student s = optional.get();

        ResumeDTO dto = new ResumeDTO();

        dto.fullName = s.getFullName();
        dto.email = s.getEmail();
        dto.phone = s.getPhone();
        dto.linkedin = s.getLinkedin();
        dto.github = s.getGithub();
        dto.portfolio = s.getPortfolio();
        dto.location = s.getLocation();
        dto.summary = s.getSummary();

        dto.skills = s.getSkills();
        dto.education = s.getEducation();
        dto.projects = s.getProjects();
        dto.experience = s.getExperience();
        dto.certifications = s.getCertifications();
        dto.achievements = s.getAchievements();

        return dto;
    }

    private Map<String, Object> mapToAIFormat(ResumeDTO dto) {

    Map<String, Object> data = new HashMap<>();

    data.put("fullName", dto.fullName);
    data.put("email", dto.email);
    data.put("phone", dto.phone);
    data.put("linkedin", dto.linkedin);
    data.put("github", dto.github);
    data.put("portfolio", dto.portfolio);
    data.put("location", dto.location);
    data.put("summary", dto.summary);

    // ✅ SKILLS FIX
    Map<String, String> skills = new HashMap<>();
    skills.put("languages", String.join(", ", dto.skills != null ? dto.skills : List.of()));
    data.put("skills", skills);

    List<Map<String, Object>> education =
    (dto.education != null ? dto.education : new ArrayList<Education>())
    .stream()
    .map(e -> {
        Map<String, Object> map = new HashMap<>();
        map.put("degree", e.getDegree());
        map.put("institution", e.getCollege()); // or getCollege() (see below)
        map.put("year", e.getYear());
        map.put("cgpa", e.getCgpa());
        return map;
    })
    .toList();

    data.put("education", education);

    // ✅ PROJECTS FIX
    List<Map<String, Object>> projects = (dto.projects != null ? dto.projects : Collections.<com.example.resume.model.Project>emptyList()).stream().map(p -> {
        Map<String, Object> map = new HashMap<>();
        map.put("title", p.getTitle());
        map.put("techStack", p.getTechStack());
        map.put("startDate", p.getStartDate());
        map.put("endDate", p.getEndDate());
        map.put("description",
            p.getDescription() != null
                ? List.of(p.getDescription())
                : List.of()
        );
        return map;
    }).toList();

    data.put("projects", projects);

    // ✅ EXPERIENCE FIX
    List<Map<String, Object>> exp = (dto.experience != null ? dto.experience : Collections.<com.example.resume.model.Experience>emptyList()).stream().map(e -> {
        Map<String, Object> map = new HashMap<>();
        map.put("jobTitle", e.getRole()); // IMPORTANT
        map.put("company", e.getCompany());
        map.put("location", e.getLocation());
        map.put("startDate", "");
        map.put("endDate", "");
        map.put("responsibilities",
            e.getDescription() != null
                ? List.of(e.getDescription())
                : List.of()
        );
        return map;
    }).toList();

    data.put("experience", exp);

    data.put("certifications", dto.certifications);
    data.put("achievements", dto.achievements);

    data.put("template_type", "template1");

    return data;
}

public byte[] exportResumeForAI(String email) {

        ResumeDTO dto = getResumeByEmail(email);

        // 🔥 CRITICAL FIX
        Map<String, Object> aiData = mapToAIFormat(dto);
        System.out.println("AI DATA: " + aiData);
        String url = aiServiceUrl + "/generate-resume";

        ResponseEntity<byte[]> response = restTemplate.postForEntity(
                url,
                aiData,
                byte[].class
        );

        return response.getBody();
    }

}
