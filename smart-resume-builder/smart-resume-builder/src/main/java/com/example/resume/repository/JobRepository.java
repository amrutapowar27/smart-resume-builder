package com.example.resume.repository;

import com.example.resume.model.JobRequirement;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends MongoRepository<JobRequirement, String> {
    // We don't even need custom queries here yet! 
    // MongoRepository gives us basic save() and findById() for free.
}