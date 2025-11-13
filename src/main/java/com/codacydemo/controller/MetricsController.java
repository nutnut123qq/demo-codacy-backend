package com.codacydemo.controller;

import com.codacydemo.dto.MetricsDTO;
import com.codacydemo.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/repositories/{repositoryId}/metrics")
@CrossOrigin(origins = "http://localhost:3000")
public class MetricsController {

    private final RepositoryService repositoryService;

    @Autowired
    public MetricsController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping
    public Mono<ResponseEntity<MetricsDTO>> getMetrics(@PathVariable String repositoryId) {
        return repositoryService.getRepositoryMetrics(repositoryId)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}



