package com.fit.tracker.model.workouts;

import com.fit.tracker.model.User;
import com.fit.tracker.model.enums.Intensity;
import com.fit.tracker.model.enums.PerformanceLevel;
import com.fit.tracker.model.enums.StrengthWorkoutType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkoutsModelTest {

    @Test
    void runningWorkout_ShouldHandleLombokMethods() {
        RunningWorkout workout = new RunningWorkout();
        workout.setId(1L);
        workout.setDistanceInMeters(5000);
        workout.setDate(LocalDate.now());
        workout.setIntensity(Intensity.HIGH);
        workout.setKcal(500);
        workout.setDurationInMinutes(30);
        User user = new User();
        workout.setUser(user);

        assertEquals(5000, workout.getDistanceInMeters());
        assertEquals(1L, workout.getId());
        assertEquals(Intensity.HIGH, workout.getIntensity());
        assertEquals(user, workout.getUser());
        assertTrue(workout.toString().contains("distanceInMeters=5000"));
    }

    @Test
    void strengthWorkout_ShouldHandleLombokMethods() {
        StrengthWorkout workout = new StrengthWorkout();
        workout.setStrengthWorkoutType(StrengthWorkoutType.FULL_BODY);
        workout.setKcal(300);

        assertEquals(StrengthWorkoutType.FULL_BODY, workout.getStrengthWorkoutType());
        assertEquals(300, workout.getKcal());
        assertTrue(workout.toString().contains("strengthWorkoutType=FULL_BODY"));
    }

    @Test
    void padelWorkout_ShouldHandleLombokMethods() {
        PadelWorkout workout = new PadelWorkout();
        workout.setPerformanceLevel(PerformanceLevel.EXCELLENT);
        workout.setDurationInMinutes(90);

        assertEquals(PerformanceLevel.EXCELLENT, workout.getPerformanceLevel());
        assertEquals(90, workout.getDurationInMinutes());
        assertTrue(workout.toString().contains("performanceLevel=EXCELLENT"));
    }
}
