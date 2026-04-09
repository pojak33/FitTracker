package com.fit.tracker.service;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.User;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.repository.WorkoutRepository;
import com.fit.tracker.util.WorkoutMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class WorkoutService {
    private final WorkoutRepository workoutRepository;
    private final WorkoutMapper workoutMapper;

    public WorkoutService(WorkoutRepository workoutRepository, WorkoutMapper workoutMapper) {
        this.workoutRepository = workoutRepository;
        this.workoutMapper = workoutMapper;
    }

    public BaseWorkout addWorkoutSessionToUser(WorkoutDTO workoutDTO, User user){
        BaseWorkout workout = workoutMapper.toEntity(workoutDTO);
        workout.setUser(user);

        return workoutRepository.save(workout);
    }

    public boolean removeWorkoutSessionFromUser(Long id, User user){
        return workoutRepository.findById(id)
                .map(workout -> {
                    user.removeWorkout(workout);
                    return true;
                }).orElse(false);
    }
}
