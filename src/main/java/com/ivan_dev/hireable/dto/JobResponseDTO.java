package com.ivan_dev.hireable.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.ivan_dev.hireable.model.enums.JobLevel;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponseDTO {

    private Long id;
    private String title;
    private String description;
    private BigDecimal salaryLowerEnd;
    private BigDecimal salaryHigherEnd;
    private JobLevel level;
}