package com.ivan_dev.hireable.controller;

import com.ivan_dev.hireable.dto.JobCreateDTO;
import com.ivan_dev.hireable.dto.JobResponseDTO;
import com.ivan_dev.hireable.model.enums.JobLevel;
import com.ivan_dev.hireable.service.JobService;
import com.ivan_dev.hireable.service.JobSchedulerService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    @Autowired
    private JobService jobService;
    
    @Autowired
    private JobSchedulerService jobSchedulerService;

    @GetMapping
    public ResponseEntity<List<JobResponseDTO>> getAllJobs() {
        List<JobResponseDTO> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDTO> getJobById(@PathVariable Long id) {
        return jobService.getJobById(id)
                .map(job -> ResponseEntity.ok(job))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<JobResponseDTO> createJob(@RequestBody JobCreateDTO jobCreateDTO) {
        JobResponseDTO createdJob = jobService.createJob(jobCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdJob);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobResponseDTO> updateJob(@PathVariable Long id, @RequestBody JobCreateDTO jobCreateDTO) {
        return jobService.updateJob(id, jobCreateDTO)
                .map(job -> ResponseEntity.ok(job))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        boolean deleted = jobService.deleteJob(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<List<JobResponseDTO>> getJobsByLevel(@PathVariable JobLevel level) {
        List<JobResponseDTO> jobs = jobService.getJobsByLevel(level);
        return ResponseEntity.ok(jobs);
    }

    @GetMapping("/search")
    public ResponseEntity<List<JobResponseDTO>> searchJobsByTitle(@RequestParam String title) {
        List<JobResponseDTO> jobs = jobService.searchJobsByTitle(title);
        return ResponseEntity.ok(jobs);
    }
    
    @PostMapping("/fetch-external")
    public ResponseEntity<String> fetchExternalJobs() {
        try {
            jobSchedulerService.fetchAndSaveJobs();
            return ResponseEntity.ok("Job fetch completed successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching jobs: " + e.getMessage());
        }
    }
}