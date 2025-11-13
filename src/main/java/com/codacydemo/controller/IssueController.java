package com.codacydemo.controller;

import com.codacydemo.dto.IssueDTO;
import com.codacydemo.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/repositories/{repositoryId}/issues")
@CrossOrigin(origins = "http://localhost:3000")
public class IssueController {

    private final RepositoryService repositoryService;

    @Autowired
    public IssueController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping
    public Mono<ResponseEntity<List<IssueDTO>>> getIssues(
            @PathVariable String repositoryId,
            @RequestParam(required = false) String commitId) {
        return repositoryService.getRepositoryIssues(repositoryId, commitId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/{issueId}")
    public Mono<ResponseEntity<IssueDTO>> getIssueById(
            @PathVariable String repositoryId,
            @PathVariable String issueId) {
        // For demo, return first issue if found
        return repositoryService.getRepositoryIssues(repositoryId, null)
                .map(issues -> {
                    if (!issues.isEmpty()) {
                        return ResponseEntity.ok(issues.get(0));
                    }
                    return ResponseEntity.notFound().build();
                })
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}



