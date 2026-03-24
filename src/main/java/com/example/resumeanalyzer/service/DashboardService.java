package main.java.com.example.resumeanalyzer.service;

import com.example.resumeanalyzer.entity.JobDescription;
import com.example.resumeanalyzer.entity.ParsedResume;
import com.example.resumeanalyzer.repository.JobDescriptionRepository;
import com.example.resumeanalyzer.repository.ParsedResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ParsedResumeRepository parsedResumeRepository;
    private final JobDescriptionRepository jobDescriptionRepository;

    public List<JobDescription> getRecommendedJobs(String userEmail) {
        Optional<ParsedResume> resumeOpt = parsedResumeRepository.findByUserEmail(userEmail);
        if (resumeOpt.isEmpty()) {
            throw new RuntimeException("Resume not found for user: " + userEmail);
        }

        ParsedResume resume = resumeOpt.get();
        List<String> resumeSkills = Arrays.asList(resume.getSkills().split(", "));

        List<JobDescription> allJobs = jobDescriptionRepository.findAll();
        List<Map<String, Object>> rankedJobs = new ArrayList<>();

        for (JobDescription job : allJobs) {
            List<String> requiredSkills = Arrays.asList(job.getRequiredSkills().split(", "));
            double matchPercentage = calculateMatchPercentage(requiredSkills, resumeSkills);

            Map<String, Object> jobMatch = new HashMap<>();
            jobMatch.put("jobId", job.getId());
            jobMatch.put("title", job.getTitle());
            jobMatch.put("description", job.getDescription());
            jobMatch.put("matchPercentage", matchPercentage);
            rankedJobs.add(jobMatch);
        }

        rankedJobs.sort((a, b) -> Double.compare((double) b.get("matchPercentage"), (double) a.get("matchPercentage")));

        // Convert back to JobDescription objects with match info
        List<JobDescription> sortedJobs = new ArrayList<>();
        for (Map<String, Object> jobMap : rankedJobs) {
            JobDescription job = new JobDescription();
            job.setId((Long) jobMap.get("jobId"));
            job.setTitle((String) jobMap.get("title"));
            job.setDescription((String) jobMap.get("description"));
            job.setRequiredSkills("Match: " + jobMap.get("matchPercentage") + "%"); // Show match %
            sortedJobs.add(job);
        }

        return sortedJobs;
    }

    private double calculateMatchPercentage(List<String> requiredSkills, List<String> resumeSkills) {
        int matched = (int) resumeSkills.stream().filter(requiredSkills::contains).count();
        return (double) matched / requiredSkills.size() * 100;
    }
}
