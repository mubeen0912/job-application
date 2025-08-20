package com.example.jobapplication.repository;

import com.example.jobapplication.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Jobrepo extends JpaRepository<Job, Integer> {
    Job findById(int id);

    //void deleteById(int id);
}
