package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Trainer;
import com.example.fittrack.core.model.WorkoutPlan;
import com.example.fittrack.core.model.enums.WorkoutStatus;
import com.example.fittrack.core.repository.WorkoutPlanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public final class FakeWorkoutPlan {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakeWorkoutPlan.class);

    private final WorkoutPlanRepository workoutPlanRepository;

    public FakeWorkoutPlan(final WorkoutPlanRepository workoutPlanRepository) {
        this.workoutPlanRepository = workoutPlanRepository;
    }

    // 2 πλάνα ανά trainer: ένα ACTIVE και ένα DRAFT
    public List<WorkoutPlan> create(final List<Trainer> trainers) {
        List<WorkoutPlan> plans = new ArrayList<>();
        for (Trainer trainer : trainers) {
            WorkoutPlan fullBody = new WorkoutPlan(trainer, "Full Body",
                    "Προπόνηση όλου του σώματος, 3 φορές την εβδομάδα");
            fullBody.setTrainerNotes("Ζέσταμα 10 λεπτά πριν ξεκινήσεις");
            fullBody.setStatus(WorkoutStatus.ACTIVE);
            plans.add(fullBody);

            WorkoutPlan cardio = new WorkoutPlan(trainer, "Cardio & Core",
                    "Αερόβια άσκηση και κορμός");
            cardio.setStatus(WorkoutStatus.DRAFT);
            plans.add(cardio);
        }
        workoutPlanRepository.saveAll(plans);

        LOGGER.info("{} Fake Workout Plans have been created", plans.size());

        return plans;
    }
}
