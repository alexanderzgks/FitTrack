package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.PersonType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findAllByType(PersonType type);

    Optional<Person> findFirstByOrderByCreatedAtDesc();

    Optional<Person> findByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByMobilePhoneNumber(final String mobilePhoneNumber);
}
