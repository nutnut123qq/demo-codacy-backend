package com.codacydemo.controller;

import com.codacydemo.dto.RepositoryDTO;
import com.codacydemo.service.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/repositories")
@CrossOrigin(origins = "http://localhost:3000")
public class RepositoryController {

    private final RepositoryService repositoryService;

    @Autowired
    public RepositoryController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping
    public Mono<ResponseEntity<List<RepositoryDTO>>> getAllRepositories() {
        return repositoryService.getAllRepositories()
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<RepositoryDTO>> getRepositoryById(@PathVariable String id) {
        return repositoryService.getRepositoryById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}



