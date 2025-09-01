package com.ivan_dev.hireable.model.entity;

import com.ivan_dev.hireable.model.enums.JobLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@Entity
@Table(name = "jobs")
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "salary_lower_end", precision = 10, scale = 2)
    private BigDecimal salaryLowerEnd;

    @Column(name = "salary_higher_end", precision = 10, scale = 2)
    private BigDecimal salaryHigherEnd;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobLevel level;

    @Column
    private String company;

    @Column
    private String location;

    @Column(name = "external_id")
    private String externalId;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Skill> skills;
}