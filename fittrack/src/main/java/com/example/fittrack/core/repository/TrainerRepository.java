package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.Trainer;
import com.example.fittrack.core.model.enums.Speciality;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    Optional<Trainer> findByPerson_PersonId(final Long personId);

    Optional<Trainer> findByPerson_EmailAddressIgnoreCase(final String emailAddress);

    boolean existsByPerson_PersonId(final Long personId);

    List<Trainer> findAllByCityIgnoreCase(final String city);

    // Trainers που έχουν τη συγκεκριμένη ειδικότητα (join στον πίνακα trainer_speciality)
    List<Trainer> findAllBySpecialitiesContaining(final Speciality speciality);

    List<Trainer> findAllByCityIgnoreCaseAndSpecialitiesContaining(final String city, final Speciality speciality);
}
