package com.ivan_dev.hireable.service;

import com.ivan_dev.hireable.dto.JobCreateDTO;
import com.ivan_dev.hireable.dto.JobResponseDTO;
import com.ivan_dev.hireable.repository.JobRepository;

import com.ivan_dev.hireable.model.entity.Job;
import com.ivan_dev.hireable.model.enums.JobLevel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<JobResponseDTO> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<JobResponseDTO> getJobById(Long id) {
        return jobRepository.findById(id)
                .map(this::convertToResponseDTO);
    }

    public JobResponseDTO createJob(JobCreateDTO jobCreateDTO) {
        Job job = convertToEntity(jobCreateDTO);
        Job savedJob = jobRepository.save(job);
        return convertToResponseDTO(savedJob);
    }

    public Optional<JobResponseDTO> updateJob(Long id, JobCreateDTO jobCreateDTO) {
        return jobRepository.findById(id)
                .map(existingJob -> {
                    existingJob.setTitle(jobCreateDTO.getTitle());
                    existingJob.setDescription(jobCreateDTO.getDescription());
                    existingJob.setSalaryLowerEnd(jobCreateDTO.getSalaryLowerEnd());
                    existingJob.setSalaryHigherEnd(jobCreateDTO.getSalaryHigherEnd());
                    existingJob.setLevel(jobCreateDTO.getLevel());
                    return convertToResponseDTO(jobRepository.save(existingJob));
                });
    }

    public boolean deleteJob(Long id) {
        if (jobRepository.existsById(id)) {
            jobRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<JobResponseDTO> getJobsByLevel(JobLevel level) {
        return jobRepository.findByLevel(level)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<JobResponseDTO> searchJobsByTitle(String title) {
        return jobRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private JobResponseDTO convertToResponseDTO(Job job) {
        JobResponseDTO dto = new JobResponseDTO();
        dto.setId(job.getId());
        dto.setTitle(job.getTitle());
        dto.setDescription(job.getDescription());
        dto.setSalaryLowerEnd(job.getSalaryLowerEnd());
        dto.setSalaryHigherEnd(job.getSalaryHigherEnd());
        dto.setLevel(job.getLevel());
        return dto;
    }

    private Job convertToEntity(JobCreateDTO dto) {
        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setSalaryLowerEnd(dto.getSalaryLowerEnd());
        job.setSalaryHigherEnd(dto.getSalaryHigherEnd());
        job.setLevel(dto.getLevel());
        return job;
    }
}