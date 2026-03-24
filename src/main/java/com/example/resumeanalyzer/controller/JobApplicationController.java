package main.java.com.example.resumeanalyzer.controller;

import com.example.resumeanalyzer.entity.JobApplication;
import com.example.resumeanalyzer.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping("/apply/{jobId}")
    public ResponseEntity<String> applyForJob(@RequestParam String userEmail, @PathVariable Long jobId) {
        return ResponseEntity.ok(jobApplicationService.applyForJob(userEmail, jobId));
    }

    @GetMapping("/my-applications")
    public ResponseEntity<List<JobApplication>> getUserApplications(@RequestParam String userEmail) {
        return ResponseEntity.ok(jobApplicationService.getUserApplications(userEmail));
    }
    @GetMapping("/all")
    @  PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<JobApplication>> getAllApplications() {
    return ResponseEntity.ok(jobApplicationService.getAllApplications());
    }

    @PutMapping("/update-status/{applicationId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> updateApplicationStatus(@PathVariable Long applicationId, @RequestParam String status) {
    return ResponseEntity.ok(jobApplicationService.updateApplicationStatus(applicationId, status));
}


}
