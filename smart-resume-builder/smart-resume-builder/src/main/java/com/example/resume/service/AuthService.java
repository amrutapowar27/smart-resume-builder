package com.example.resume.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.resume.dto.RegisterRequest;
import com.example.resume.model.Admin;
import com.example.resume.model.Student;
import com.example.resume.repository.AdminRepository;
import com.example.resume.repository.StudentRepository;
import com.example.resume.security.JwtService;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final AdminRepository adminRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(StudentRepository studentRepository, AdminRepository adminRepository, JwtService jwtService) {
        this.studentRepository = studentRepository;
        this.adminRepository = adminRepository;
        this.jwtService = jwtService;
    }

    private String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    // ================= REGISTER =================
    public String register(RegisterRequest request) {
        String email = normalizeEmail(request.getEmail());

        if (studentRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Student student = new Student();
        student.setFullName(request.getFullName());
        student.setEmail(email);
        student.setPassword(passwordEncoder.encode(request.getPassword()));
        student.setCgpa(request.getCgpa());
        student.setRole(request.getRole());
        student.setBranch(request.getBranch());

        studentRepository.save(student);

        return "User Registered Successfully!";
    }

    // ================= LOGIN =================
    public String login(String email, String password) {
        String normalizedEmail = normalizeEmail(email);

        List<Student> students = studentRepository.findAllByEmail(normalizedEmail);

        if (students.isEmpty()) {
            throw new RuntimeException("Invalid credentials");
        }

        for (Student student : students) {
            if (student.getPassword() != null && passwordEncoder.matches(password, student.getPassword())) {
                return jwtService.generateToken(normalizedEmail, student.getRole());
            }
        }

        throw new RuntimeException("Invalid credentials");
    }

    // ================= ADMIN REGISTER =================
    public String adminRegister(RegisterRequest request) {
        String email = normalizeEmail(request.getEmail());

        if (adminRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        Admin admin = new Admin();
        admin.setFullName(request.getFullName());
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole(request.getRole() != null ? request.getRole() : "ADMIN");

        adminRepository.save(admin);

        return "Admin Registered Successfully!";
    }

    // ================= ADMIN LOGIN =================
    public String adminLogin(String email, String password) {
        String normalizedEmail = normalizeEmail(email);

        List<Admin> admins = adminRepository.findAllByEmail(normalizedEmail);

        if (admins.isEmpty()) {
            throw new RuntimeException("Invalid credentials");
        }

        for (Admin admin : admins) {
            if (admin.getPassword() != null && passwordEncoder.matches(password, admin.getPassword())) {
                return jwtService.generateToken(normalizedEmail, admin.getRole());
            }
        }

        throw new RuntimeException("Invalid credentials");
    }
}
