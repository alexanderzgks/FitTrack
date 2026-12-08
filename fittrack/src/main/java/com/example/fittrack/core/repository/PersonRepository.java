package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.PersonType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findAllByType(PersonType type);

    Optional<Person> findFirstByOrderByCreatedAtDesc();

    Optional<Person> findByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByMobilePhoneNumber(final String mobilePhoneNumber);


    // Native queries: μετράνε ΚΑΙ τους ανενεργούς, γιατί το unique constraint της βάσης τους μετράει.
    @Query(value = "SELECT COUNT(*) FROM person WHERE LOWER(email_address) = LOWER(:email)", nativeQuery = true)
    long countByEmailIncludingInactive(@Param("email") final String emailAddress);

    @Query(value = "SELECT COUNT(*) FROM person WHERE mobile_phone_number = :phone", nativeQuery = true)
    long countByMobileIncludingInactive(@Param("phone") final String mobilePhoneNumber);
}
