package com.codacydemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DependencyDTO {
    private String name;
    private String version;
    private Integer vulnerabilities;
    private String severity; // Critical, High, Medium, Low
    private String description;
}



