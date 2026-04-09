package com.fit.tracker.controller;

import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.security.JwtAuthenticationFilter;
import com.fit.tracker.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Set;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(McpController.class)
@AutoConfigureMockMvc(addFilters = false)
class McpControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void getWorkoutsByUserId_ShouldReturnWorkouts() throws Exception {
        WorkoutDTO workout = new WorkoutDTO();
        workout.setTipo("RUNNING");
        Set<WorkoutDTO> workouts = Collections.singleton(workout);

        when(userService.getWorkoutsByUserId(1L)).thenReturn(workouts);

        mockMvc.perform(get("/mcp/workouts")
                .param("idUser", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tipo").value("RUNNING"));
    }
}
