package main.java.com.example.resumeanalyzer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "offer_response")
    private String offerResponse; // Values: Pending, Accepted, Rejected

    private String userEmail;
    private Long jobId;
    private String status; // Pending, Accepted, Rejected
}
