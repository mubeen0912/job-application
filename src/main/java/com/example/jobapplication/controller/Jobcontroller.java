package com.example.jobapplication.controller;

import com.example.jobapplication.model.Job;
import com.example.jobapplication.service.Jobservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Jobcontroller {
    @Autowired
    Jobservice jobservice;
    @GetMapping("hello")
    public String hello() {
        return "Hello World";
    }
    // ALL THE BELOW COMMENTED LINE IS USED IF WE DIDNT USE H2 DATABASE USING JPA
//    @PostMapping("jobs")
//    public String addjob(@RequestBody Job job){
//        jobservice.addjob(job);
//        int num=job.getId();
//        job.setId(num++);
//        System.out.println(num);
//        System.out.println(job.getId());
//        return "your "+ job.getJobname()+" Job added successfully";
//    }
//    @GetMapping("jobs")
//    public List<Job> getalljobs(){
//     return jobservice.getalljobs();
//    }
//
//    @GetMapping("jobs/{id}") // id refers the varaible we are entering in link after jobs
//    public Job getjobbyid(@PathVariable int id){ // P.var assigns the entered id in this int id.
//        Job job = jobservice.getbyid(id);
//        if(job == null) return null; // we can return interms of empty object using new ky.wrd with all paramters.
//        return job;
//    }

    @PostMapping("jobs")
    public String addjob(@RequestBody Job job){
        jobservice.addjob(job);
        return "Your "+job.getJobname()+" Job is added successfully";
    }
    @GetMapping("jobs")
    public List<Job> getalljobs(){
     return jobservice.getalljobs();
    }

    @GetMapping("jobs/{id}") // id refers the varaible we are entering in link after jobs
    public Job getjobbyid(@PathVariable int id){ // P.var assigns the entered id in this int id.
       return jobservice.findjobbyid(id);
    }

    @DeleteMapping("jobs")
    public String deletejob(@RequestBody Job job){
        jobservice.deletejob(job);
    return "Job is deleted successfully";
    }

    @DeleteMapping("jobs/{id}")
    public String deletejobbyid(@PathVariable int id){
        jobservice.deletejob_byid(id);
        return "Job is deleted successfully";
    }
}
