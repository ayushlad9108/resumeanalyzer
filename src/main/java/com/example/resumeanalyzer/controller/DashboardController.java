package main.java.com.example.resumeanalyzer.controller;

import com.example.resumeanalyzer.entity.JobDescription;
import com.example.resumeanalyzer.entity.ParsedResume;
import com.example.resumeanalyzer.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/all")
    public ResponseEntity<List<ParsedResume>> getAllResumes() {
        return ResponseEntity.ok(dashboardService.getAllResumes());
    }

    @GetMapping("/{userEmail}")
    public ResponseEntity<ParsedResume> getUserResume(@PathVariable String userEmail) {
        return ResponseEntity.ok(dashboardService.getUserResume(userEmail));
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<JobDescription>> getAllJobs() {
        return ResponseEntity.ok(dashboardService.getAllJobs());
    }

    @GetMapping("/job/match/{jobId}")
    public ResponseEntity<List<Map<String, Object>>> getMatchedResumes(@PathVariable Long jobId) {
        return ResponseEntity.ok(dashboardService.getMatchedResumesForJob(jobId));
    }

    
    @GetMapping("/recommended-jobs/{userEmail}")
    public ResponseEntity<List<JobDescription>> getRecommendedJobs(@PathVariable String userEmail) {
        return ResponseEntity.ok(dashboardService.getRecommendedJobs(userEmail));
    }
}
