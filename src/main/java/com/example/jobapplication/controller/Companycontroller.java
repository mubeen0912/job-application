package com.example.jobapplication.controller;

import com.example.jobapplication.model.Company;
import com.example.jobapplication.service.Companyservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Companycontroller {
    @Autowired
    private Companyservice companyservice;



    @PostMapping("/company")
    public String addCompany(@RequestBody Company company) {
        companyservice.addcompany(company);
        return "Company is added successfully";
    }

    @GetMapping("/company")
    public List<Company> getallcompanies() {
        return companyservice.getallcompanies();

    }

    @GetMapping("company/{id}")
    public Company getcompany_byid(@PathVariable int id) {
        return companyservice.getcompany_byid(id);
    }

    @DeleteMapping("company/{id}")
    public String deletecompany(@PathVariable int id) {
        companyservice.deletecompany_byid(id);
        return "Company is deleted successfully";
    }
}
