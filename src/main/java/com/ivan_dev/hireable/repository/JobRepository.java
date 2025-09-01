package com.ivan_dev.hireable.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ivan_dev.hireable.model.entity.Job;
import com.ivan_dev.hireable.model.enums.JobLevel;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    List<Job> findByLevel(JobLevel level);
    
    List<Job> findByTitleContainingIgnoreCase(String title);
    
    Optional<Job> findByExternalId(String externalId);
    
    @Query("SELECT j FROM Job j WHERE j.salaryLowerEnd >= :minSalary AND j.salaryHigherEnd <= :maxSalary")
    List<Job> findBySalaryRange(@Param("minSalary") BigDecimal minSalary, @Param("maxSalary") BigDecimal maxSalary);
    
    @Query("SELECT j FROM Job j JOIN j.skills s WHERE s.title = :skillTitle")
    List<Job> findBySkillTitle(@Param("skillTitle") String skillTitle);
}