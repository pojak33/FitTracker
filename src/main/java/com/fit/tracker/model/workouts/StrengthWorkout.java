package com.fit.tracker.model.workouts;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.enums.StrengthWorkoutType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(callSuper=true)
@DiscriminatorValue("STRENGTH")
@AllArgsConstructor
@NoArgsConstructor
public class StrengthWorkout extends BaseWorkout {
    @Enumerated(EnumType.STRING)
    protected StrengthWorkoutType strengthWorkoutType;
}
