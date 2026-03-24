# Resume Analyzer Job Portal

A comprehensive Spring Boot job portal application that intelligently matches candidates to job positions through automated resume analysis and skill-based matching algorithms.

## 🚀 Features

### For Job Seekers
- **Resume Upload & Parsing**: Upload PDF/Word resumes with automatic parsing using Apache Tika
- **Skill Extraction**: Automatic extraction of skills, experience, and contact information
- **Smart Job Matching**: Get matched to relevant jobs based on skill compatibility
- **Application Tracking**: Monitor application status (Pending, Accepted, Rejected)
- **OAuth2 Authentication**: Secure login via Google and GitHub

### For Employers
- **Job Posting**: Create detailed job descriptions with required skills
- **Candidate Matching**: View ranked candidates with match percentages
- **Application Management**: Track and respond to job applications
- **Skill-Based Filtering**: Find candidates based on specific skill requirements

### Core Features
- **Intelligent Matching Algorithm**: Calculates skill compatibility percentages
- **Email Notifications**: Automated email alerts for application updates
- **Dashboard Analytics**: Comprehensive overview of job postings and applications
- **Secure Authentication**: OAuth2 integration with role-based access control

## 🛠 Technology Stack

- **Backend**: Spring Boot 3.4.3
- **Language**: Java 24
- **Database**: MySQL 8
- **Authentication**: Spring Security with OAuth2
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven
- **Document Processing**: Apache Tika 2.9.1
- **NLP Processing**: Apache OpenNLP 2.1.1
- **PDF Processing**: iText7 7.1.16

## 📋 Prerequisites

- Java 24 or higher
- Maven 3.6+
- MySQL 8.0+
- Google/GitHub OAuth2 credentials
- Gmail account with App Password for email services

## 🚀 Quick Start

### 1. Database Setup
```sql
CREATE DATABASE resume_analyzer;
```

### 2. Configuration
Update `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/resume_analyzer
spring.datasource.username=root
spring.datasource.password=yourpassword

# OAuth2 Configuration
spring.security.oauth2.client.registration.google.client-id=YOUR_GOOGLE_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_GOOGLE_CLIENT_SECRET

spring.security.oauth2.client.registration.github.client-id=YOUR_GITHUB_CLIENT_ID
spring.security.oauth2.client.registration.github.client-secret=YOUR_GITHUB_CLIENT_SECRET

# Email Configuration
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_APP_PASSWORD
```

### 3. Build and Run
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📁 Project Structure

```
src/main/java/com/example/resumeanalyzer/
├── controller/          # REST API endpoints
│   ├── DashboardController.java
│   ├── JobApplicationController.java
│   ├── JobController.java
│   ├── ResumeController.java
│   └── ResumeParsingController.java
├── entity/             # JPA entities
│   ├── JobApplication.java
│   ├── JobDescription.java
│   ├── ParsedResume.java
│   ├── Resume.java
│   └── User.java
├── repository/         # JPA repositories
├── service/           # Business logic
│   ├── ResumeParsingService.java
│   ├── SkillMatchingService.java
│   ├── JobApplicationService.java
│   └── EmailService.java
├── config/            # Security configuration
└── ResumeanalyzerApplication.java
```

## 🔌 API Endpoints

### Resume Management
- `POST /api/resume/upload` - Upload and parse resume
- `GET /api/resume/parse/{resumeId}` - Get parsed resume data

### Job Management
- `POST /api/job/add` - Add new job description
- `GET /api/job/match/{jobId}` - Get matched candidates for job
- `PUT /api/job/offer-response/{applicationId}` - Respond to job offer

### Application Management
- `POST /api/application/apply` - Apply for a job
- `GET /api/application/status/{applicationId}` - Check application status

### Dashboard
- `GET /api/dashboard/stats` - Get platform statistics
- `GET /api/dashboard/jobs` - Get job listings
- `GET /api/dashboard/applications` - Get application history

## 🧠 How It Works

### Resume Parsing Process
1. User uploads resume (PDF/Word)
2. Apache Tika extracts text content
3. OpenNLP processes and extracts:
   - Personal information (name, email, phone)
   - Skills and competencies
   - Work experience
   - Education details
4. Extracted data is stored in `ParsedResume` entity

### Skill Matching Algorithm
1. Job descriptions include required skills
2. System compares job skills with candidate skills
3. Calculates match percentage: `(matched_skills / total_required_skills) * 100`
4. Candidates are ranked by match percentage
5. Employers view ranked candidate lists

### Application Flow
1. Candidates upload resumes
2. Employers post jobs with skill requirements
3. System matches candidates to jobs automatically
4. Candidates apply for matched positions
5. Employers review and respond to applications
6. Email notifications sent for status updates

## 🔐 Authentication & Security

- **OAuth2 Integration**: Google and GitHub login
- **Role-Based Access**: USER and ADMIN roles
- **Secure Endpoints**: Method-level security with `@PreAuthorize`
- **CSRF Protection**: Enabled for web forms
- **Session Management**: Secure session handling

## 📊 Database Schema

### Key Tables
- `users` - User authentication and profile data
- `job_descriptions` - Job postings and requirements
- `resumes` - Uploaded resume files
- `parsed_resumes` - Extracted resume data
- `job_applications` - Application tracking and status

## 🧪 Testing

```bash
# Run unit tests
mvn test

# Run integration tests
mvn test -Dtest=**/*IntegrationTest

# Run with coverage
mvn test jacoco:report
```

## 📧 Email Configuration

To enable email notifications:
1. Enable 2-factor authentication on your Gmail account
2. Generate an App Password
3. Update `application.properties` with your credentials
4. Configure email templates in `resources/templates/`

## 🚀 Deployment

### Docker Deployment
```bash
# Build Docker image
docker build -t resume-analyzer .

# Run with MySQL
docker-compose up -d
```

### Production Considerations
- Use environment variables for sensitive data
- Configure production database connection pool
- Enable HTTPS and security headers
- Set up monitoring and logging
- Configure backup strategies

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For issues and questions:
- Create an issue on GitHub
- Check the troubleshooting section
- Review the API documentation

## 🔮 Future Enhancements

- [ ] Machine Learning for improved matching
- [ ] Video resume support
- [ ] Mobile application
- [ ] Advanced analytics dashboard
- [ ] Integration with ATS systems
- [ ] Multi-language support
- [ ] Real-time notifications
- [ ] Interview scheduling

---

**Built with ❤️ using Spring Boot**
