package com.ivan_dev.hireable.service;

import com.ivan_dev.hireable.dto.external.ExternalJobDTO;
import com.ivan_dev.hireable.dto.external.JobApiResponse;
import com.ivan_dev.hireable.model.entity.Job;
import com.ivan_dev.hireable.model.enums.JobLevel;
import com.ivan_dev.hireable.repository.JobRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Optional;

@Slf4j
@Service
public class JobSchedulerService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${job.api.url:https://jsearch.p.rapidapi.com/search}")
    private String apiUrl;

    @Value("${job.api.key:}")
    private String apiKey;

    @Value("${job.api.host:jsearch.p.rapidapi.com}")
    private String apiHost;

    @Scheduled(fixedRate = 86400000) // 24 hours in milliseconds
    public void fetchAndSaveJobs() {
        log.info("Starting scheduled job fetch from external API...");
        
        if (apiKey == null || apiKey.trim().isEmpty()) {
            log.warn("API key not configured, skipping job fetch");
            return;
        }

        try {
            String[] queries = {"Software Engineer", "Java Developer", "Python Developer", 
                              "JavaScript Developer", "React Developer", "Node.js Developer"};
            
            for (String query : queries) {
                fetchJobsForQuery(query);
                Thread.sleep(1000); // Rate limiting
            }
            
            log.info("Completed scheduled job fetch");
        } catch (Exception e) {
            log.error("Error during scheduled job fetch", e);
        }
    }

    private void fetchJobsForQuery(String query) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-RapidAPI-Key", apiKey);
            headers.set("X-RapidAPI-Host", apiHost);

            String url = String.format("%s?query=%s&page=1&num_pages=1", apiUrl, query.replace(" ", "%20"));
            
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<JobApiResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, JobApiResponse.class);

            if (response.getBody() != null && response.getBody().getData() != null) {
                for (ExternalJobDTO externalJob : response.getBody().getData()) {
                    saveJobIfNotExists(externalJob);
                }
                log.info("Processed {} jobs for query: {}", 
                        response.getBody().getData().size(), query);
            }
        } catch (Exception e) {
            log.error("Error fetching jobs for query: " + query, e);
        }
    }

    private void saveJobIfNotExists(ExternalJobDTO externalJob) {
        if (externalJob.getId() == null || externalJob.getTitle() == null) {
            return;
        }

        // Check if job already exists by external ID
        Optional<Job> existingJob = jobRepository.findByExternalId(externalJob.getId());
        if (existingJob.isPresent()) {
            return;
        }

        try {
            Job job = Job.builder()
                    .title(externalJob.getTitle())
                    .description(cleanDescription(externalJob.getDescription()))
                    .company(externalJob.getCompany())
                    .location(buildLocation(externalJob.getCity(), externalJob.getCountry()))
                    .salaryLowerEnd(externalJob.getMinSalary())
                    .salaryHigherEnd(externalJob.getMaxSalary())
                    .level(determineJobLevel(externalJob))
                    .externalId(externalJob.getId())
                    .build();

            jobRepository.save(job);
            log.debug("Saved job: {} at {}", job.getTitle(), job.getCompany());
        } catch (Exception e) {
            log.error("Error saving job: " + externalJob.getTitle(), e);
        }
    }

    private String cleanDescription(String description) {
        if (description == null) return null;
        // Remove HTML tags and limit length
        String cleaned = description.replaceAll("<[^>]*>", "");
        return cleaned.length() > 2000 ? cleaned.substring(0, 2000) + "..." : cleaned;
    }

    private String buildLocation(String city, String country) {
        if (city != null && country != null) {
            return city + ", " + country;
        } else if (city != null) {
            return city;
        } else if (country != null) {
            return country;
        }
        return null;
    }

    private JobLevel determineJobLevel(ExternalJobDTO externalJob) {
        String title = externalJob.getTitle().toLowerCase();
        Object experience = externalJob.getRequiredExperience();
        
        if (title.contains("senior") || title.contains("lead") || title.contains("principal")) {
            return JobLevel.SENIOR;
        } else if (title.contains("junior") || title.contains("entry") || title.contains("intern")) {
            return JobLevel.JUNIOR;
        } else if (experience != null) {
            String expStr = experience.toString().toLowerCase();
            if (expStr.contains("senior") || expStr.contains("5+") || expStr.contains("5 +")) {
                return JobLevel.SENIOR;
            } else if (expStr.contains("junior") || expStr.contains("entry") || expStr.contains("0-2")) {
                return JobLevel.JUNIOR;
            }
        }
        
        return JobLevel.MEDIOR; // Default to medior
    }
}