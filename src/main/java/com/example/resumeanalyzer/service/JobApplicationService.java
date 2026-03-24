package main.java.com.example.resumeanalyzer.service;

import com.example.resumeanalyzer.entity.JobApplication;
import com.example.resumeanalyzer.repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;

    public String applyForJob(String userEmail, Long jobId) {
        JobApplication application = new JobApplication();
        application.setUserEmail(userEmail);
        application.setJobId(jobId);
        application.setStatus("Pending");

        jobApplicationRepository.save(application);
        return "Application submitted successfully!";
    }

    public List<JobApplication> getUserApplications(String userEmail) {
        return jobApplicationRepository.findByUserEmail(userEmail);
    }

    public List<JobApplication> getAllApplications() {
        return jobApplicationRepository.findAll();
    }

    public String updateApplicationStatus(Long applicationId, String status) {
        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        jobApplicationRepository.save(application);
    
        String subject = "Your Job Application Status Update";
        String body = "Hello, your job application (Job ID: " + application.getJobId() + ") has been " + status;
    
        if (status.equals("Accepted")) {
            // Generate offer letter PDF
            String userName = application.getUserEmail().split("@")[0]; // Extract name from email
            String jobTitle = "Software Engineer"; // You can dynamically fetch from job data
            String companyName = "TechCorp"; // Change this to your company name
    
            byte[] pdfData = pdfService.generateOfferLetter(userName, jobTitle, companyName);
            emailService.sendEmailWithAttachment(application.getUserEmail(), "Job Offer Letter", body, pdfData, "Offer_Letter.pdf");
        } else {
            emailService.sendEmail(application.getUserEmail(), subject, body);
        }
    
        return "Application status updated to " + status;
    }

    public String respondToOffer(Long applicationId, String response) {
        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
    
        if (!application.getStatus().equals("Accepted")) {
            throw new RuntimeException("Offer is not available for response");
        }
    
        application.setOfferResponse(response);
        jobApplicationRepository.save(application);
    
        // Notify Admin
        String subject = "Candidate Response to Offer";
        String body = "The candidate " + application.getUserEmail() + " has " + response.toLowerCase() + " the offer.";
        emailService.sendEmail("admin@company.com", subject, body);
    
        return "You have " + response.toLowerCase() + " the offer!";
    }
    
    
    
}
