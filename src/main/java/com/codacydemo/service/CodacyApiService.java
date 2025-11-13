package com.codacydemo.service;

import com.codacydemo.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class CodacyApiService {

    private final WebClient codacyWebClient;

    @Autowired
    public CodacyApiService(@Qualifier("codacyWebClient") WebClient codacyWebClient) {
        this.codacyWebClient = codacyWebClient;
    }

    public Mono<List<RepositoryDTO>> getRepositories() {
        return codacyWebClient
                .get()
                .uri("/repositories")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<RepositoryDTO>>() {})
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return empty list on error for demo purposes
                    return Mono.just(List.of());
                });
    }

    public Mono<RepositoryDTO> getRepositoryDetails(String repositoryId) {
        return codacyWebClient
                .get()
                .uri("/repositories/{id}", repositoryId)
                .retrieve()
                .bodyToMono(RepositoryDTO.class)
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return mock data for demo
                    return Mono.just(createMockRepository(repositoryId));
                });
    }

    public Mono<List<IssueDTO>> getRepositoryIssues(String repositoryId, String commitId) {
        String uri = commitId != null 
                ? "/repositories/{id}/commits/{commit}/issues"
                : "/repositories/{id}/commits/latest/issues";
        
        return codacyWebClient
                .get()
                .uri(uri, repositoryId, commitId != null ? commitId : "")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<IssueDTO>>() {})
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return mock data for demo
                    return Mono.just(createMockIssues());
                });
    }

    public Mono<MetricsDTO> getRepositoryMetrics(String repositoryId) {
        return codacyWebClient
                .get()
                .uri("/repositories/{id}/metrics", repositoryId)
                .retrieve()
                .bodyToMono(MetricsDTO.class)
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return mock data for demo
                    return Mono.just(createMockMetrics());
                });
    }

    public Mono<List<SecurityIssueDTO>> getSecurityIssues(String repositoryId) {
        return codacyWebClient
                .get()
                .uri("/repositories/{id}/security", repositoryId)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<SecurityIssueDTO>>() {})
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return mock data for demo
                    return Mono.just(createMockSecurityIssues());
                });
    }

    public Mono<List<DependencyDTO>> getDependencies(String repositoryId) {
        return codacyWebClient
                .get()
                .uri("/repositories/{id}/dependencies", repositoryId)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<DependencyDTO>>() {})
                .onErrorResume(WebClientResponseException.class, ex -> {
                    // Return mock data for demo
                    return Mono.just(createMockDependencies());
                });
    }

    // Mock data methods for demo purposes
    private RepositoryDTO createMockRepository(String id) {
        return new RepositoryDTO(
                id,
                "demo-repo",
                "github",
                "demo-org",
                "https://github.com/demo-org/demo-repo",
                "JavaScript",
                "B",
                15,
                85.5,
                java.time.LocalDateTime.now()
        );
    }

    private List<IssueDTO> createMockIssues() {
        return List.of(
                new IssueDTO("1", "src/App.js", 10, "Unused variable", "Low", "Style", "ESLint", null),
                new IssueDTO("2", "src/utils.js", 25, "Potential security issue", "High", "Security", "Bandit", null),
                new IssueDTO("3", "src/api.js", 42, "Missing error handling", "Medium", "Error", "ESLint", null)
        );
    }

    private MetricsDTO createMockMetrics() {
        return new MetricsDTO(
                "B",
                15,
                85.5,
                12,
                5.2,
                2,
                java.time.LocalDateTime.now()
        );
    }

    private List<SecurityIssueDTO> createMockSecurityIssues() {
        return List.of(
                new SecurityIssueDTO("1", "SQL Injection", "High", "src/db.js", 15, "Potential SQL injection vulnerability", "CWE-89", "A03:2021"),
                new SecurityIssueDTO("2", "Hardcoded Secret", "Critical", "src/config.js", 8, "Hardcoded API key detected", "CWE-798", "A07:2021")
        );
    }

    private List<DependencyDTO> createMockDependencies() {
        return List.of(
                new DependencyDTO("lodash", "4.17.20", 0, "Low", "No known vulnerabilities"),
                new DependencyDTO("express", "4.18.1", 1, "Medium", "1 known vulnerability"),
                new DependencyDTO("axios", "0.27.2", 2, "High", "2 known vulnerabilities")
        );
    }
}



