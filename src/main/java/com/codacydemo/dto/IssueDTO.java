package com.codacydemo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueDTO {
    private String id;
    private String file;
    private Integer line;
    private String message;
    private String severity; // Critical, High, Medium, Low
    private String category; // Security, Style, Error, Performance, Complexity
    private String tool;
    private String pattern;
}



