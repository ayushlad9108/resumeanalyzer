package main.java.com.example.resumeanalyzer.repository;

import main.java.com.example.resumeanalyzer.entity.ParsedResume;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ParsedResumeRepository extends JpaRepository<ParsedResume, Long> {
    Optional<ParsedResume> findByUserEmail(String userEmail);
}
