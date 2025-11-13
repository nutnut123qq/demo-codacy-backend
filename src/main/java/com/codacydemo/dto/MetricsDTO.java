package com.codacydemo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricsDTO {
    private String grade;
    private Integer issuesCount;
    private Double coverage;
    private Integer complexity;
    private Double duplication;
    private Integer securityIssues;
    
    @JsonProperty("lastAnalysis")
    private LocalDateTime lastAnalysis;
}



