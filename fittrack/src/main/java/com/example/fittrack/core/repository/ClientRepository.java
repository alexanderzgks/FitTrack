package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.enums.FitnessLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByPerson_PersonId(final Long personId);

    Optional<Client> findByPerson_EmailAddressIgnoreCase(final String emailAddress);

    boolean existsByPerson_PersonId(final Long personId);

    List<Client> findAllByFitnessLevel(final FitnessLevel fitnessLevel);
}
