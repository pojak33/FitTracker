package com.fit.tracker.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fit.tracker.model.dto.WorkoutDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WorkoutToolTest {

    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private WebClient webClient;

    @Mock
    private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    @Mock
    private ObjectMapper objectMapper;

    private WorkoutTool workoutTool;

    @BeforeEach
    void setUp() {
        when(webClientBuilder.baseUrl(anyString())).thenReturn(webClientBuilder);
        when(webClientBuilder.defaultHeader(anyString(), any())).thenReturn(webClientBuilder);
        when(webClientBuilder.build()).thenReturn(webClient);

        workoutTool = new WorkoutTool(webClientBuilder, objectMapper);
    }

    @Test
    void getWorkouts_WhenFound_ShouldReturnJson() throws Exception {
        Long userId = 1L;
        Set<WorkoutDTO> workouts = new HashSet<>();
        workouts.add(new WorkoutDTO());
        String expectedJson = "[{\"tipo\":\"RUNNING\"}]";

        when(webClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(any(Function.class))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(Mono.just(workouts));
        when(objectMapper.writeValueAsString(workouts)).thenReturn(expectedJson);

        String result = workoutTool.getWorkouts(userId);

        assertEquals(expectedJson, result);
    }

    @Test
    void getWorkouts_WhenEmpty_ShouldReturnNotFoundMessage() {
        Long userId = 1L;
        when(webClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(any(Function.class))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(Mono.just(Collections.emptySet()));

        String result = workoutTool.getWorkouts(userId);

        assertEquals("Nessun workout trovato per l'utente 1", result);
    }

    @Test
    void getWorkouts_WhenException_ShouldReturnErrorMessage() {
        Long userId = 1L;
        when(webClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(any(Function.class))).thenThrow(new RuntimeException("Connection error"));

        String result = workoutTool.getWorkouts(userId);

        assertTrue(result.contains("Errore nel recupero dei workout: Connection error"));
    }
}
