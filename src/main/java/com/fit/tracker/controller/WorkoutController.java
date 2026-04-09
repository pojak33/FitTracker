package com.fit.tracker.controller;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.User;
import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.service.WorkoutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workouts")
public class WorkoutController {
    private final WorkoutService workoutService;

    public  WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @PostMapping
    public ResponseEntity<BaseWorkout> addWorkout(@RequestBody WorkoutDTO workoutDTO, @AuthenticationPrincipal User loggedUser) {
        if (loggedUser == null) return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);

        return ResponseEntity.ok(workoutService.addWorkoutSessionToUser(workoutDTO, loggedUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable Long id, @AuthenticationPrincipal User loggedUser){
        if(loggedUser==null){
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        boolean deleted = workoutService.removeWorkoutSessionFromUser(id, loggedUser);

        return deleted ? new ResponseEntity<>(HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
