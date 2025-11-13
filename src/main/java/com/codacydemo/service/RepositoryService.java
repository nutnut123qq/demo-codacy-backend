package com.codacydemo.service;

import com.codacydemo.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class RepositoryService {

    private final CodacyApiService codacyApiService;

    @Autowired
    public RepositoryService(CodacyApiService codacyApiService) {
        this.codacyApiService = codacyApiService;
    }

    public Mono<List<RepositoryDTO>> getAllRepositories() {
        return codacyApiService.getRepositories();
    }

    public Mono<RepositoryDTO> getRepositoryById(String id) {
        return codacyApiService.getRepositoryDetails(id);
    }

    public Mono<List<IssueDTO>> getRepositoryIssues(String repositoryId, String commitId) {
        return codacyApiService.getRepositoryIssues(repositoryId, commitId);
    }

    public Mono<MetricsDTO> getRepositoryMetrics(String repositoryId) {
        return codacyApiService.getRepositoryMetrics(repositoryId);
    }

    public Mono<List<SecurityIssueDTO>> getSecurityIssues(String repositoryId) {
        return codacyApiService.getSecurityIssues(repositoryId);
    }

    public Mono<List<DependencyDTO>> getDependencies(String repositoryId) {
        return codacyApiService.getDependencies(repositoryId);
    }
}



