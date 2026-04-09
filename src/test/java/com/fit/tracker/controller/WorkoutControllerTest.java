package com.fit.tracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fit.tracker.model.User;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.model.workouts.RunningWorkout;
import com.fit.tracker.security.JwtUtil;
import com.fit.tracker.service.UserService;
import com.fit.tracker.service.WorkoutService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = WorkoutController.class)
@AutoConfigureMockMvc()
class WorkoutControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WorkoutService workoutService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private User testUser;
    private WorkoutDTO workoutDTO;
    private RunningWorkout workout;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

        workoutDTO = new WorkoutDTO();
        workoutDTO.setTipo("RUNNING");
        workoutDTO.setDistanceInMeters(5000);

        workout = new RunningWorkout();
        workout.setId(10L);
        workout.setDistanceInMeters(5000);
        workout.setUser(testUser);
    }

    @Test
    void addWorkout_WhenUserLogged_ShouldReturnWorkout() throws Exception {
        when(workoutService.addWorkoutSessionToUser(any(WorkoutDTO.class), any(User.class))).thenReturn(workout);

        mockMvc.perform(post("/workouts").with(user(testUser)).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(workoutDTO))).andExpect(status().isOk()).andExpect(jsonPath("$.distanceInMeters").value(5000));
    }

    @Test
    void addWorkout_WhenUserNotLogged_ShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(post("/workouts").with(csrf()).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(workoutDTO))).andExpect(status().isUnauthorized());
    }

    @Test
    void deleteWorkout_WhenUserLoggedAndExists_ShouldReturnOk() throws Exception {
        when(workoutService.removeWorkoutSessionFromUser(eq(10L), any(User.class))).thenReturn(true);

        mockMvc.perform(delete("/workouts/10").with(user(testUser)).with(csrf())).andExpect(status().isOk());
    }

    @Test
    void deleteWorkout_WhenUserLoggedAndNotExists_ShouldReturnNotFound() throws Exception {
        when(workoutService.removeWorkoutSessionFromUser(eq(10L), any(User.class))).thenReturn(false);

        mockMvc.perform(delete("/workouts/10").with(user(testUser)).with(csrf())).andExpect(status().isNotFound());
    }

    @Test
    void deleteWorkout_WhenUserNotLogged_ShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(delete("/workouts/10").with(csrf())).andExpect(status().isUnauthorized());
    }
}
