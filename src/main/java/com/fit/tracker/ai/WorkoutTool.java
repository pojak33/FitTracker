package com.fit.tracker.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fit.tracker.model.dto.WorkoutDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Set;

/**
 * Tool locale, copia di quello del MCP esterno.
 * Non dipende dal progetto MCP — chiama direttamente il suo endpoint REST.
 */

@Component
@Slf4j
public class WorkoutTool {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public WorkoutTool(WebClient.Builder builder, ObjectMapper objectMapper) {
        this.webClient = builder
                .baseUrl("http://localhost:8080")
                .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .build();
        this.objectMapper = objectMapper;
    }

    @Tool(description = """
            Recupera i workout di un utente dal sistema FitTracker.
            Usare per qualsiasi analisi o report sugli allenamenti.
            Richiede l'id utente.
            """)
    public String getWorkouts(
            @ToolParam(description = "Id dell'utente di cui recuperare i workout")
            Long idUser) {
        try {
            Set<?> workouts = webClient.get()
                                       .uri(uri -> uri
                                               .path("/mcp/workouts")
                                               .queryParam("idUser", idUser)
                                               .build())
                                       .retrieve()
                                       .bodyToMono(new ParameterizedTypeReference<Set<WorkoutDTO>>(){})
                                       .block();

            if (workouts == null || workouts.isEmpty()) {
                return "Nessun workout trovato per l'utente " + idUser;
            }

            return objectMapper.writeValueAsString(workouts);

        } catch (Exception e) {
            log.error("Errore recupero workouts per utente {}: {}", idUser, e.getMessage());
            return "Errore nel recupero dei workout: " + e.getMessage();
        }
    }
}