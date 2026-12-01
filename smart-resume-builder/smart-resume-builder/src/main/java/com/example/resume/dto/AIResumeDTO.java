package com.example.resume.dto;

import java.util.List;
import com.example.resume.model.*;

public class AIResumeDTO {

    public String fullName;
    public String email;
    public String phone;
    public String location;
    public String summary;
    public Double cgpa;

    public List<String> skills;
    public List<Education> education;
    public List<Project> projects;
    public List<Experience> experience;
    public List<Certification> certifications;
    public List<Achievement> achievements;
}