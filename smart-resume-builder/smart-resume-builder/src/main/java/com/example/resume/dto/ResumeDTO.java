package com.example.resume.dto;

import java.util.List;
import com.example.resume.model.*;

public class ResumeDTO {

    public String fullName;
    public String email;
    public String phone;
    public String linkedin;
    public String github;
    public String portfolio;
    public String location;
    public String summary;

    public List<String> skills;
    public List<Education> education;
    public List<Project> projects;
    public List<Experience> experience;
    public List<Certification> certifications;
    public List<Achievement> achievements;
}