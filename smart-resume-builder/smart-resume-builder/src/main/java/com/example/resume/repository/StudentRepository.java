package com.example.resume.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.resume.model.Student;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {

    // Existing
    Optional<Student> findByEmail(String email);

    List<Student> findAllByEmail(String email);

    // 🔥 Added from demo repo (MODIFIED for Student model)

    List<Student> findByBranchAndCgpaGreaterThanEqual(String branch, Double minCgpa);

    List<Student> findBySkillsContainingIgnoreCase(String skill);
}
