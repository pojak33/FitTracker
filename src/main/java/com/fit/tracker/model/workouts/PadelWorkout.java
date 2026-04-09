package com.fit.tracker.model.workouts;

import com.fit.tracker.model.BaseWorkout;
import com.fit.tracker.model.enums.PerformanceLevel;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(callSuper=true)
@DiscriminatorValue("PADEL")
@AllArgsConstructor
@NoArgsConstructor
public class PadelWorkout extends BaseWorkout {
    @Enumerated(EnumType.STRING)
    protected PerformanceLevel performanceLevel;
}
