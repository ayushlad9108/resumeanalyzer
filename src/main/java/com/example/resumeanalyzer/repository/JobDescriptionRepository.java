package main.java.com.example.resumeanalyzer.repository;

import main.java.com.example.resumeanalyzer.entity.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
}
