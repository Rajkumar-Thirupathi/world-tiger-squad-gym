package com.worldtigersquad.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "workout_plans")
public class WorkoutPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private String description;

    @Enumerated(EnumType.STRING)
    private WorkoutCategory category;

    private String exercises;
    private String duration;
    private String difficulty;

    @ManyToOne
    @JoinColumn(name = "assigned_member_id")
    private Member assignedMember;

    @ManyToOne
    @JoinColumn(name = "created_by_trainer_id")
    private Trainer createdByTrainer;

    private boolean active = true;

    public enum WorkoutCategory {
        WEIGHT_LOSS, MUSCLE_GAIN, STRENGTH, COMPETITION_PREPARATION
    }
}