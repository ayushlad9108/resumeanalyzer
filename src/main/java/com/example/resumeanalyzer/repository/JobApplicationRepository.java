package main.java.com.example.resumeanalyzer.repository;

import com.example.resumeanalyzer.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByUserEmail(String userEmail);
}
