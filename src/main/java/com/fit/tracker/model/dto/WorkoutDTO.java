package com.fit.tracker.model.dto;

import com.fit.tracker.model.enums.Intensity;
import com.fit.tracker.model.enums.PerformanceLevel;
import com.fit.tracker.model.enums.StrengthWorkoutType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkoutDTO {
    private String tipo;
    private LocalDate date;
    private Intensity intensity;
    private StrengthWorkoutType strengthWorkoutType;
    private PerformanceLevel performanceLevel;
    private Integer distanceInMeters;
    private Integer durationInMinutes;
    private Integer kcal;
}
