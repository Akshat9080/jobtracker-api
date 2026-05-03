package com.example.jobtrackerapi.service;

import com.example.jobtrackerapi.model.JobApplicationModel;
import com.example.jobtrackerapi.model.StatsModel;
import com.example.jobtrackerapi.model.UserModel;
import com.example.jobtrackerapi.repository.JobApplicationRepository;
import com.example.jobtrackerapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.jobtrackerapi.enums.ApplicationStatus.*;

@Service
public class JobApplicationService {
    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Autowired
    private UserRepository userRepository;

    public JobApplicationModel createJob(JobApplicationModel jobApplication, String username) {
        UserModel user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        jobApplication.setUser(user);
        return jobApplicationRepository.save(jobApplication);
    }

    public List<JobApplicationModel> getJobsByuser(String username) {
        UserModel user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        return jobApplicationRepository.findByUser(user);
    }

    public JobApplicationModel updateJob(JobApplicationModel jobApplication, long id){
        JobApplicationModel existingJob = jobApplicationRepository.findById(id).orElseThrow(() -> new RuntimeException(("Job not found")));
        existingJob.setCompanyName(jobApplication.getCompanyName());
        existingJob.setStatus(jobApplication.getStatus());
        existingJob.setRole(jobApplication.getRole());
        existingJob.setAppliedDate(jobApplication.getAppliedDate());
        return jobApplicationRepository.save(existingJob);
    }

    public void deleteJob(long id){
        if(!jobApplicationRepository.existsById(id)){
            throw new RuntimeException("No id found");
        }
        jobApplicationRepository.deleteById(id);
    }

    public Page<JobApplicationModel> findJobsByPagination(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return jobApplicationRepository.findAll(pageable);
    }

    public StatsModel getStats(String username){
        UserModel user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        StatsModel stats = new StatsModel();

        stats.setApplied(jobApplicationRepository.countByUserAndStatus(user, APPLIED));
        stats.setInterview(jobApplicationRepository.countByUserAndStatus(user, INTERVIEW));
        stats.setOffer(jobApplicationRepository.countByUserAndStatus(user, OFFER));
        stats.setRejected(jobApplicationRepository.countByUserAndStatus(user, REJECTED));
        stats.setTotal(stats.getApplied() + stats.getInterview() + stats.getOffer() + stats.getRejected());
        return stats;
    }

}
