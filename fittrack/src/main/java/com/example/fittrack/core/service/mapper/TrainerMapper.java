package com.example.fittrack.core.service.mapper;

import com.example.fittrack.core.model.Trainer;
import com.example.fittrack.core.service.model.trainer.TrainerView;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class TrainerMapper {

    public TrainerView convertTrainerToTrainerView(final Trainer trainer) {
        if (trainer == null) throw new NullPointerException();
        return new TrainerView(
                trainer.getId(),
                trainer.getBio(),
                trainer.getCity(),
                trainer.getYearsExperience(),
                Set.copyOf(trainer.getSpecialities()) // copy: the view must not hold the JPA collection
        );
    }
}
