package com.codacydemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SecurityIssueDTO {
    private String id;
    private String type;
    private String severity; // Critical, High, Medium, Low
    private String file;
    private Integer line;
    private String message;
    private String cwe;
    private String owasp;
}



