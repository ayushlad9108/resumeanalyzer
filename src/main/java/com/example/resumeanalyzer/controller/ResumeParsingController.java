package main.java.com.example.resumeanalyzer.controller;

import com.example.resumeanalyzer.entity.ParsedResume;
import com.example.resumeanalyzer.service.ResumeParsingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeParsingController {

    private final ResumeParsingService resumeParsingService;

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateResume(@PathVariable Long id, @RequestBody ParsedResume updatedResume) {
        return ResponseEntity.ok(resumeParsingService.updateResume(id, updatedResume));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteResume(@PathVariable Long id) {
        return ResponseEntity.ok(resumeParsingService.deleteResume(id));
    }
}
