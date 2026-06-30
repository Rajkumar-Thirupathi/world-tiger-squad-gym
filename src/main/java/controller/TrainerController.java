package com.worldtigersquad.controller;

import com.worldtigersquad.model.Trainer;
import com.worldtigersquad.model.User;
import com.worldtigersquad.model.WorkoutPlan;
import com.worldtigersquad.service.TrainerService;
import com.worldtigersquad.service.UserService;
import com.worldtigersquad.service.WorkoutPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainer")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TrainerController {

    private final TrainerService trainerService;
    private final WorkoutPlanService workoutPlanService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/add")
    public ResponseEntity<?> addTrainer(@RequestBody Trainer trainer) {
        try {
            Trainer savedTrainer = trainerService.createTrainer(trainer);
            return ResponseEntity.ok(savedTrainer);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error adding trainer: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trainer> getTrainer(@PathVariable Long id) {
        return trainerService.getTrainerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trainer> updateTrainer(@PathVariable Long id,
                                                 @RequestBody Trainer trainer) {
        trainer.setId(id);
        return ResponseEntity.ok(trainerService.updateTrainer(trainer));
    }

    @GetMapping("/{id}/workouts")
    public ResponseEntity<List<WorkoutPlan>> getTrainerWorkouts(@PathVariable Long id) {
        return ResponseEntity.ok(workoutPlanService.getWorkoutPlansByTrainerId(id));
    }

    @PostMapping("/workouts")
    public ResponseEntity<WorkoutPlan> createWorkoutPlan(@RequestBody WorkoutPlan workoutPlan) {
        return ResponseEntity.ok(workoutPlanService.createWorkoutPlan(workoutPlan));
    }

    @PutMapping("/workouts/{id}")
    public ResponseEntity<WorkoutPlan> updateWorkoutPlan(@PathVariable Long id,
                                                         @RequestBody WorkoutPlan workoutPlan) {
        workoutPlan.setId(id);
        return ResponseEntity.ok(workoutPlanService.updateWorkoutPlan(workoutPlan));
    }
}