package com.example.jobapplication.service;

import com.example.jobapplication.model.Job;
import com.example.jobapplication.repository.Jobrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Jobservice {
    @Autowired
    Jobrepo jobrepo;

    public void addjob(Job job) {
        jobrepo.save(job);
    }

    public List<Job> getalljobs() {
        return jobrepo.findAll();
    }

    public Job findjobbyid(int id) {
       return jobrepo.findById(id);
    }

    public void deletejob(Job job) {
        jobrepo.delete(job);
    }

    public void deletejob_byid(int id) {
        jobrepo.deleteById(id);
    }

    // ALL THE BELOW COMMENTED LINE IS USED IF WE DIDNT USE H2 DATABASE USING JPA

//    List<Job> jobs = new ArrayList<>();
//
//// job is added using below mtd
//    public void addjob(Job job) {
//        jobs.add(job);
//    }
//
//    public List<Job> getalljobs() {
//        return jobs;
//    }
//
//    public Job getbyid(int id) {
//        for (Job job : jobs) { // when using this Job job , Job obj is created by spring , tats why we can access the getId().
//            if (job.getId() == id) {
//             return job;
//            }
//        }
//        return null;
//    }
}
