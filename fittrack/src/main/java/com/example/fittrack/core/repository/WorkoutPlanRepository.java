package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.WorkoutPlan;
import com.example.fittrack.core.model.enums.WorkoutStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {

    List<WorkoutPlan> findAllByTrainer_Id(final Long trainerId);

    List<WorkoutPlan> findAllByTrainer_IdAndStatus(final Long trainerId, final WorkoutStatus status);

    List<WorkoutPlan> findAllByStatus(final WorkoutStatus status);

    List<WorkoutPlan> findAllByTitleContainingIgnoreCase(final String title);
}
