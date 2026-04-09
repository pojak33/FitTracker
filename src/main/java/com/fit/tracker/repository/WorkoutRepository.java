package com.fit.tracker.repository;

import com.fit.tracker.model.BaseWorkout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<BaseWorkout, Long> {
}
