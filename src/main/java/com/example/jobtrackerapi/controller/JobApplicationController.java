package com.example.jobtrackerapi.controller;

import com.example.jobtrackerapi.model.JobApplicationModel;
import com.example.jobtrackerapi.model.StatsModel;
import com.example.jobtrackerapi.service.JobApplicationService;
import com.example.jobtrackerapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @Autowired
    private UserService userService;


    @PostMapping("/create")
    public JobApplicationModel createJob(@Valid @RequestBody JobApplicationModel jobApplication, Principal principal) {
        return jobApplicationService.createJob(jobApplication,principal.getName());
    }

    @GetMapping("/all")
    public List<JobApplicationModel> getAllJobs(Principal principal){
        return jobApplicationService.getJobsByuser(principal.getName());
    }

    @GetMapping("/paginated")
    public Page<JobApplicationModel> findJobByPagination(@RequestParam(defaultValue = "0") int page ,@RequestParam(defaultValue = "5") int size){
        return jobApplicationService.findJobsByPagination(page,size);
    }

    @GetMapping("/stats")
    public StatsModel getJobStats(Principal principal){
        return jobApplicationService.getStats(principal.getName());
    }

    @PutMapping("/update/{id}")
    public JobApplicationModel updateJobById(@Valid @RequestBody JobApplicationModel jobApplication,@PathVariable long id){
        return jobApplicationService.updateJob(jobApplication,id);
    }

    @DeleteMapping("delete/{id}")
    public void deleteById(@PathVariable long id){
        jobApplicationService.deleteJob(id);
    }

}
