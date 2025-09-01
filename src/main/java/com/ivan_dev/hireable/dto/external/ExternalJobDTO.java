package com.ivan_dev.hireable.dto.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExternalJobDTO {
    
    private String id;
    
    @JsonProperty("job_title")
    private String title;
    
    @JsonProperty("job_description")
    private String description;
    
    @JsonProperty("employer_name")
    private String company;
    
    @JsonProperty("job_city")
    private String city;
    
    @JsonProperty("job_country")
    private String country;
    
    @JsonProperty("job_min_salary")
    private BigDecimal minSalary;
    
    @JsonProperty("job_max_salary")
    private BigDecimal maxSalary;
    
    @JsonProperty("job_employment_type")
    private String employmentType;
    
    @JsonProperty("job_required_experience")
    private Object requiredExperience;
    
    @JsonProperty("job_required_skills")
    private List<String> requiredSkills;
}