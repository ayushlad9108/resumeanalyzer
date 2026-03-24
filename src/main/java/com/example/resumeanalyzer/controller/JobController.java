package main.java.com.example.resumeanalyzer.controller;

import main.java.com.example.resumeanalyzer.service.SkillMatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/job")
@RequiredArgsConstructor
public class JobController {

    private final SkillMatchingService skillMatchingService;

    @PostMapping("/add")
    public ResponseEntity<String> addJob(@RequestParam String title, 
                                         @RequestParam String description, 
                                         @RequestParam List<String> requiredSkills) {
        return ResponseEntity.ok(skillMatchingService.addJobDescription(title, description, requiredSkills));
    }

    @GetMapping("/match/{jobId}")
    public ResponseEntity<List<Map<String, Object>>> matchResumes(@PathVariable Long jobId) {
        return ResponseEntity.ok(skillMatchingService.matchResumesWithJob(jobId));
    }

    @PutMapping("/offer-response/{applicationId}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<String> respondToOffer(@PathVariable Long applicationId, @RequestParam String response) {
    return ResponseEntity.ok(jobApplicationService.respondToOffer(applicationId, response));
}

}
