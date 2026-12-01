package com.example.resume.model;

public class Project {

    private String title;
    private String techStack;
    private String startDate;
    private String endDate;
    private String description;
    private String githubLink;

    public Project() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTechStack() { return techStack; }
    public void setTechStack(String techStack) { this.techStack = techStack; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getGithubLink() { return githubLink; }
    public void setGithubLink(String githubLink) { this.githubLink = githubLink; }
}