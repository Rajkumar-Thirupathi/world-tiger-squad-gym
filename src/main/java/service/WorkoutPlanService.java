package com.worldtigersquad.service;

import com.worldtigersquad.model.WorkoutPlan;
import com.worldtigersquad.repository.WorkoutPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;

    public WorkoutPlan createWorkoutPlan(WorkoutPlan workoutPlan) {
        return workoutPlanRepository.save(workoutPlan);
    }

    public List<WorkoutPlan> getAllWorkoutPlans() {
        return workoutPlanRepository.findAll();
    }

    public Optional<WorkoutPlan> getWorkoutPlanById(Long id) {
        return workoutPlanRepository.findById(id);
    }

    public List<WorkoutPlan> getWorkoutPlansByMemberId(Long memberId) {
        return workoutPlanRepository.findByAssignedMemberId(memberId);
    }

    public List<WorkoutPlan> getWorkoutPlansByCategory(WorkoutPlan.WorkoutCategory category) {
        return workoutPlanRepository.findByCategory(category);
    }

    public List<WorkoutPlan> getWorkoutPlansByTrainerId(Long trainerId) {
        return workoutPlanRepository.findByCreatedByTrainerId(trainerId);
    }

    public WorkoutPlan updateWorkoutPlan(WorkoutPlan workoutPlan) {
        return workoutPlanRepository.save(workoutPlan);
    }

    public void deleteWorkoutPlan(Long id) {
        workoutPlanRepository.deleteById(id);
    }
}