package com.fit.tracker.util;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.model.workouts.PadelWorkout;
import com.fit.tracker.model.workouts.RunningWorkout;
import com.fit.tracker.model.workouts.StrengthWorkout;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class WorkoutMapper {

    public BaseWorkout toEntity(WorkoutDTO workoutDTO) {
        return switch(workoutDTO.getTipo()) {
            case "STRENGTH" -> {
                StrengthWorkout strengthWorkout = new StrengthWorkout();
                fillBaseFields(strengthWorkout, workoutDTO);
                strengthWorkout.setStrengthWorkoutType(workoutDTO.getStrengthWorkoutType());
                yield strengthWorkout;
            }

            case "RUNNING" -> {
                RunningWorkout runningWorkout = new RunningWorkout();
                fillBaseFields(runningWorkout, workoutDTO);
                runningWorkout.setDistanceInMeters(workoutDTO.getDistanceInMeters());
                yield runningWorkout;
            }

            case "PADEL" -> {
                PadelWorkout padelWorkout = new PadelWorkout();
                fillBaseFields(padelWorkout, workoutDTO);
                padelWorkout.setPerformanceLevel(workoutDTO.getPerformanceLevel());
                yield padelWorkout;
            }

            default -> throw new IllegalStateException("Unexpected value: " + workoutDTO.getTipo());
        };
    }

    public Set<WorkoutDTO> toDTO(Set<BaseWorkout> entitiesWorkouts) {
        ModelMapper modelMapper = new ModelMapper();
        Set<WorkoutDTO> workouts = new HashSet<>();

        entitiesWorkouts.forEach(workout -> {
            WorkoutDTO workoutDTO = modelMapper.map(workout, WorkoutDTO.class);
            setTipo(workout, workoutDTO);
            workouts.add(workoutDTO);
        });

        return workouts;
    }

    private void fillBaseFields(BaseWorkout baseWorkout, WorkoutDTO workoutDTO) {
        baseWorkout.setDate(workoutDTO.getDate());
        baseWorkout.setKcal(workoutDTO.getKcal());
        baseWorkout.setIntensity(workoutDTO.getIntensity());
        baseWorkout.setDurationInMinutes(workoutDTO.getDurationInMinutes());
    }

    private void setTipo(BaseWorkout baseWorkout, WorkoutDTO workoutDTO) {
        switch (baseWorkout.getClass().getSimpleName().toUpperCase()) {
            case "RUNNINGWORKOUT":
                workoutDTO.setTipo("RUNNING");
                break;
            case "PADEL":
                workoutDTO.setTipo("PADELWORKOUT");
                break;
            case "STRENGTH":
                workoutDTO.setTipo("STRENGTHWORKOUT");
                break;
        }
    }


}
