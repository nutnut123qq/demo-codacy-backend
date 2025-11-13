package com.codacydemo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RepositoryDTO {
    private String id;
    private String name;
    private String provider; // github, gitlab, bitbucket
    private String organization;
    private String url;
    private String language;
    private String grade;
    private Integer issuesCount;
    private Double coverage;
    
    @JsonProperty("lastAnalysis")
    private LocalDateTime lastAnalysis;
}



