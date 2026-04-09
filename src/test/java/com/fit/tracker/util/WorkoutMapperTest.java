package com.fit.tracker.util;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.model.enums.Intensity;
import com.fit.tracker.model.enums.PerformanceLevel;
import com.fit.tracker.model.enums.StrengthWorkoutType;
import com.fit.tracker.model.workouts.PadelWorkout;
import com.fit.tracker.model.workouts.RunningWorkout;
import com.fit.tracker.model.workouts.StrengthWorkout;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class WorkoutMapperTest {

    private WorkoutMapper workoutMapper;

    @BeforeEach
    void setUp() {
        workoutMapper = new WorkoutMapper();
    }

    @Test
    void toEntity_StrengthWorkout_ShouldReturnCorrectEntity() {
        WorkoutDTO dto = new WorkoutDTO();
        dto.setTipo("STRENGTH");
        dto.setStrengthWorkoutType(StrengthWorkoutType.FULL_BODY);
        dto.setDate(LocalDate.now());
        dto.setIntensity(Intensity.HIGH);
        dto.setKcal(300);
        dto.setDurationInMinutes(45);

        BaseWorkout entity = workoutMapper.toEntity(dto);

        assertTrue(entity instanceof StrengthWorkout);
        assertEquals(StrengthWorkoutType.FULL_BODY, ((StrengthWorkout) entity).getStrengthWorkoutType());
        assertEquals(dto.getDate(), entity.getDate());
        assertEquals(dto.getIntensity(), entity.getIntensity());
        assertEquals(dto.getKcal(), entity.getKcal());
        assertEquals(dto.getDurationInMinutes(), entity.getDurationInMinutes());
    }

    @Test
    void toEntity_RunningWorkout_ShouldReturnCorrectEntity() {
        WorkoutDTO dto = new WorkoutDTO();
        dto.setTipo("RUNNING");
        dto.setDistanceInMeters(5000);
        dto.setDate(LocalDate.now());

        BaseWorkout entity = workoutMapper.toEntity(dto);

        assertTrue(entity instanceof RunningWorkout);
        assertEquals(5000, ((RunningWorkout) entity).getDistanceInMeters());
    }

    @Test
    void toEntity_PadelWorkout_ShouldReturnCorrectEntity() {
        WorkoutDTO dto = new WorkoutDTO();
        dto.setTipo("PADEL");
        dto.setPerformanceLevel(PerformanceLevel.EXCELLENT);
        dto.setDate(LocalDate.now());

        BaseWorkout entity = workoutMapper.toEntity(dto);

        assertTrue(entity instanceof PadelWorkout);
        assertEquals(PerformanceLevel.EXCELLENT, ((PadelWorkout) entity).getPerformanceLevel());
    }

    @Test
    void toEntity_UnexpectedType_ShouldThrowException() {
        WorkoutDTO dto = new WorkoutDTO();
        dto.setTipo("UNKNOWN");

        assertThrows(IllegalStateException.class, () -> workoutMapper.toEntity(dto));
    }

    @Test
    void toDTO_ShouldReturnCorrectSetOfDTOs() {
        Set<BaseWorkout> entities = new HashSet<>();
        RunningWorkout running = new RunningWorkout();
        running.setDistanceInMeters(3000);
        running.setDate(LocalDate.now());
        entities.add(running);

        Set<WorkoutDTO> result = workoutMapper.toDTO(entities);

        assertEquals(1, result.size());
        WorkoutDTO dto = result.iterator().next();
        assertEquals("RUNNING", dto.getTipo());
        assertEquals(3000, dto.getDistanceInMeters());
    }
}
