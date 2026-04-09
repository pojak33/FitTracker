package com.fit.tracker.service;
 
import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.User;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.repository.WorkoutRepository;
import com.fit.tracker.util.WorkoutMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class WorkoutServiceTest {

    @Mock
    private WorkoutRepository workoutRepository;

    @Mock
    private WorkoutMapper workoutMapper;

    @InjectMocks
    private WorkoutService workoutService;

    private User user;
    private WorkoutDTO workoutDTO;
    private BaseWorkout workout;

    @BeforeEach
    void setUp() {
        user = spy(new User());
        user.setId(1L);

        workoutDTO = new WorkoutDTO();
        workoutDTO.setTipo("RUNNING");

        workout = mock(BaseWorkout.class);
    }

    @Test
    void addWorkoutSessionToUser_ShouldReturnSavedWorkout() {
        when(workoutMapper.toEntity(workoutDTO)).thenReturn(workout);
        when(workoutRepository.save(workout)).thenReturn(workout);

        BaseWorkout result = workoutService.addWorkoutSessionToUser(workoutDTO, user);

        assertNotNull(result);
        verify(workoutMapper).toEntity(workoutDTO);
        verify(workout).setUser(user);
        verify(workoutRepository).save(workout);
    }

    @Test
    void removeWorkoutSessionFromUser_WhenWorkoutExists_ShouldRemoveAndReturnTrue() {
        Long workoutId = 1L;
        when(workoutRepository.findById(workoutId)).thenReturn(Optional.of(workout));

        boolean result = workoutService.removeWorkoutSessionFromUser(workoutId, user);

        assertTrue(result);
        verify(workoutRepository).findById(workoutId);
        verify(user).removeWorkout(workout);
    }

    @Test
    void removeWorkoutSessionFromUser_WhenWorkoutDoesNotExist_ShouldReturnFalse() {
        Long workoutId = 1L;
        when(workoutRepository.findById(workoutId)).thenReturn(Optional.empty());

        boolean result = workoutService.removeWorkoutSessionFromUser(workoutId, user);

        assertFalse(result);
        verify(workoutRepository).findById(workoutId);
        verify(user, never()).removeWorkout(any());
    }
}
