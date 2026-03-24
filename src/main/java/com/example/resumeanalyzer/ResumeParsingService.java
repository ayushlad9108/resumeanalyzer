package main.java.com.example.resumeanalyzer;

import main.java.com.example.resumeanalyzer.entity.ParsedResume;
import main.java.com.example.resumeanalyzer.repository.ParsedResumeRepository;
import lombok.RequiredArgsConstructor;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ResumeParsingService {

    private final ParsedResumeRepository parsedResumeRepository;
    private final Tika tika = new Tika();

    public String parseResume(String filePath, String userEmail) {
        try {
            File file = new File(filePath);
            String content = tika.parseToString(file);

            String name = extractName(content);
            String email = extractEmail(content);
            String phone = extractPhone(content);
            String skills = extractSkills(content);
            String experience = extractExperience(content);

            ParsedResume parsedResume = new ParsedResume();
            parsedResume.setUserEmail(userEmail);
            parsedResume.setName(name);
            parsedResume.setEmail(email);
            parsedResume.setPhone(phone);
            parsedResume.setSkills(skills);
            parsedResume.setExperience(experience);
            
            parsedResumeRepository.save(parsedResume);

            return "Resume parsed successfully!";
        } catch (Exception e) {
            return "Error parsing resume: " + e.getMessage();
        }
    }

    private String extractName(String text) {
        // Assuming name appears at the beginning of the resume
        return text.split("\n")[0].trim();
    }

    private String extractEmail(String text) {
        Pattern pattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group() : "Not Found";
    }

    private String extractPhone(String text) {
        Pattern pattern = Pattern.compile("\\b\\d{10}\\b");
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group() : "Not Found";
    }

    private String extractSkills(String text) {
        // Simple keyword matching (Can be improved with NLP)
        String[] skills = {"Java", "Python", "Spring Boot", "Machine Learning", "React", "SQL"};
        StringBuilder foundSkills = new StringBuilder();
        for (String skill : skills) {
            if (text.toLowerCase().contains(skill.toLowerCase())) {
                foundSkills.append(skill).append(", ");
            }
        }
        return foundSkills.length() > 0 ? foundSkills.toString() : "Not Found";
    }

    private String extractExperience(String text) {
        Pattern pattern = Pattern.compile("\\d+ years? experience");
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group() : "Not Found";
    }
}
