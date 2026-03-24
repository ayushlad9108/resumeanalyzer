package main.java.com.example.resumeanalyzer.service;

import main.java.com.example.resumeanalyzer.entity.JobDescription;
import main.java.com.example.resumeanalyzer.entity.ParsedResume;
import main.java.com.example.resumeanalyzer.repository.JobDescriptionRepository;
import main.java.com.example.resumeanalyzer.repository.ParsedResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillMatchingService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final ParsedResumeRepository parsedResumeRepository;

    public String addJobDescription(String title, String description, List<String> requiredSkills) {
        JobDescription job = new JobDescription();
        job.setTitle(title);
        job.setDescription(description);
        job.setRequiredSkills(String.join(", ", requiredSkills));
        jobDescriptionRepository.save(job);
        return "Job description added successfully!";
    }

    public List<Map<String, Object>> matchResumesWithJob(Long jobId) {
        Optional<JobDescription> jobOpt = jobDescriptionRepository.findById(jobId);
        if (jobOpt.isEmpty()) {
            throw new RuntimeException("Job not found!");
        }
        JobDescription job = jobOpt.get();
        List<String> requiredSkills = Arrays.asList(job.getRequiredSkills().split(", "));

        List<ParsedResume> allResumes = parsedResumeRepository.findAll();
        List<Map<String, Object>> rankedCandidates = new ArrayList<>();

        for (ParsedResume resume : allResumes) {
            List<String> resumeSkills = Arrays.asList(resume.getSkills().split(", "));
            double matchPercentage = calculateMatchPercentage(requiredSkills, resumeSkills);

            Map<String, Object> candidate = new HashMap<>();
            candidate.put("name", resume.getName());
            candidate.put("email", resume.getEmail());
            candidate.put("skills", resume.getSkills());
            candidate.put("matchPercentage", matchPercentage);
            rankedCandidates.add(candidate);
        }

        rankedCandidates.sort((a, b) -> Double.compare((double) b.get("matchPercentage"), (double) a.get("matchPercentage")));
        return rankedCandidates;
    }

    private double calculateMatchPercentage(List<String> requiredSkills, List<String> resumeSkills) {
        int matched = (int) resumeSkills.stream().filter(requiredSkills::contains).count();
        return (double) matched / requiredSkills.size() * 100;
    }
}
