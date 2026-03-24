package main.java.com.example.resumeanalyzer.service;

import com.example.resumeanalyzer.entity.Resume;
import com.example.resumeanalyzer.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;

    private static final String UPLOAD_DIR = "uploads/";

    public String uploadResume(MultipartFile file, String userEmail) throws IOException {
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String filePath = UPLOAD_DIR + file.getOriginalFilename();
        file.transferTo(Paths.get(filePath));

        Resume resume = new Resume();
        resume.setFileName(file.getOriginalFilename());
        resume.setFilePath(filePath);
        resume.setUserEmail(userEmail);
        resumeRepository.save(resume);

        return "File uploaded successfully: " + filePath;
    }

    public Optional<Resume> getResume(Long id) {
        return resumeRepository.findById(id);
    }
}
