package com.ivan_dev.hireable.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class JobCreateDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Salary lower end is required")
    @Positive(message = "Salary lower end must be positive")
    private BigDecimal salaryLowerEnd;

    @NotNull(message = "Salary higher end is required")
    @Positive(message = "Salary higher end must be positive")
    private BigDecimal salaryHigherEnd;

    @NotNull(message = "Job level is required")
    private JobLevel level;
}