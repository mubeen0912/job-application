package com.example.jobapplication.model;

import jakarta.persistence.*;

import java.util.List;


@Entity
public class Company {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
  private String companyName;
  private String title;
  private String description;

  @OneToMany
  private List<Job> jobs;

    public Company(int id, String companyName, String title, String description) {
        this.id = id;
        this.companyName = companyName;
        this.title = title;
        this.description = description;
    }

    public Company() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
