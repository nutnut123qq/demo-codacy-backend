package com.codacydemo.controller;

import com.codacydemo.dto.DependencyDTO;
import com.codacydemo.dto.SecurityIssueDTO;
import com.codacydemo.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/repositories/{repositoryId}")
@CrossOrigin(origins = "http://localhost:3000")
public class SecurityController {

    private final RepositoryService repositoryService;

    @Autowired
    public SecurityController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping("/security")
    public Mono<ResponseEntity<List<SecurityIssueDTO>>> getSecurityIssues(@PathVariable String repositoryId) {
        return repositoryService.getSecurityIssues(repositoryId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/dependencies")
    public Mono<ResponseEntity<List<DependencyDTO>>> getDependencies(@PathVariable String repositoryId) {
        return repositoryService.getDependencies(repositoryId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}



