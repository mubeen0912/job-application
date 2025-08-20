package com.example.jobapplication.service;

import com.example.jobapplication.model.Company;
import com.example.jobapplication.repository.Companyrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Companyservice {
    @Autowired
    private Companyrepo companyrepo;
    public void addcompany(Company company) {
     companyrepo.save(company);
    }

    public List<Company> getallcompanies() {
         return companyrepo.findAll();
    }

    public Company getcompany_byid(int id) {
        return companyrepo.findById(id).orElse(null); // ✅ Correct usage
    }



    public void deletecompany_byid(int id) {
        companyrepo.deleteById(id);
    }
}
