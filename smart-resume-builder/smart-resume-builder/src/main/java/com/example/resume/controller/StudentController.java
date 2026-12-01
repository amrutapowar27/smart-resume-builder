package com.example.resume.controller;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.resume.dto.ResumeDTO;
import com.example.resume.model.Student;
import com.example.resume.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    private String getEmail(Principal principal) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login required");
        }
        return principal.getName();
    }

    @GetMapping("/me")
    public Student getMyProfile(Principal principal) {
        String email = getEmail(principal);
        return studentService.getByEmail(email).orElse(new Student());
    }

    @PutMapping("/update")
    public Student updateProfile(Principal principal, @RequestBody Student student) {
        String email = getEmail(principal);
        return studentService.updateProfile(email, student);
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable String id) {
        return studentService.getProfile(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable String id) {
        studentService.deleteProfile(id);
        return "Student deleted successfully";
    }

    @GetMapping("/resume")
    public ResumeDTO getResume(Principal principal) {
        String email = getEmail(principal);
        return studentService.getResumeByEmail(email);
    }

    @GetMapping("/resume/export")
    public ResponseEntity<byte[]> exportResume(Principal principal) {
        String email = getEmail(principal);
        byte[] pdf = studentService.exportResumeForAI(email);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=resume.pdf")
                .body(pdf);
    }
}
