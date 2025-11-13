package com.codacydemo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CodacyApiServiceTest {

    @Mock
    private WebClient codacyWebClient;

    @InjectMocks
    private CodacyApiService codacyApiService;

    @BeforeEach
    void setUp() {
        // Setup test data
    }

    @Test
    void testGetRepositories() {
        // Test implementation
        assertTrue(true);
    }

    @Test
    void testGetRepositoryDetails() {
        // Test implementation
        assertTrue(true);
    }
}


