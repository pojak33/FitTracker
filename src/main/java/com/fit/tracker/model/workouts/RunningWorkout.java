package com.fit.tracker.model.workouts;

import com.fit.tracker.model.BaseWorkout;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(callSuper=true)
@DiscriminatorValue("RUNNING")
@AllArgsConstructor
@NoArgsConstructor
public class RunningWorkout extends BaseWorkout {
    @Column(name = "distance_in_meters")
    protected Integer distanceInMeters;
}
