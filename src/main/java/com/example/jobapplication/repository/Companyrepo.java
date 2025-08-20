package com.example.jobapplication.repository;

import com.example.jobapplication.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Companyrepo extends JpaRepository<Company,Integer> {
}
