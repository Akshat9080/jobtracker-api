package com.example.jobtrackerapi.repository;

import com.example.jobtrackerapi.enums.ApplicationStatus;
import com.example.jobtrackerapi.model.JobApplicationModel;
import com.example.jobtrackerapi.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplicationModel, Long> {
    List<JobApplicationModel> findByUser(UserModel user);
    long countByUserAndStatus(UserModel user, ApplicationStatus status);
}
