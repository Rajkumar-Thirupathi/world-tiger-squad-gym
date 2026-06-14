package com.worldtigersquad.repository;

import com.worldtigersquad.model.WorkoutPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    List<WorkoutPlan> findByAssignedMemberId(Long memberId);
    List<WorkoutPlan> findByCategory(WorkoutPlan.WorkoutCategory category);
    List<WorkoutPlan> findByCreatedByTrainerId(Long trainerId);
}