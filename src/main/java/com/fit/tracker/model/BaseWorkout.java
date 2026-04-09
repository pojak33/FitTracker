package com.fit.tracker.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fit.tracker.model.enums.Intensity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Getter
@Setter
@ToString
@DiscriminatorColumn(name = "tipo")
@Table(name = "base_workout")
public abstract class BaseWorkout implements TrainingActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Column(name = "date")
    protected LocalDate date;

    @Enumerated(EnumType.STRING)
    protected Intensity intensity;

    @Column(name = "duration_in_minutes")
    protected Integer durationInMinutes;

    @Column(name = "kcal")
    protected Integer kcal;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
}
