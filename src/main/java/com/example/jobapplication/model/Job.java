package com.example.jobapplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.context.annotation.Bean;

import javax.annotation.processing.Generated;

@Entity

public class Job {
    @Id
    private int id;
    private String jobname;
    private String description;
    private String area;
    private String location;

    public Job(int id, String jobname, String description, String area, String location) {
        this.id = id;
        this.jobname = jobname;
        this.description = description;
        this.area = area;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Job() {

    }
}
