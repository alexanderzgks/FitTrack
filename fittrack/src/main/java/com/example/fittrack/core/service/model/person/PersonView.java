package com.example.fittrack.core.service.model.person;

import com.example.fittrack.core.model.enums.PersonType;

import java.time.LocalDate;

/**
 * PersonView (DTO) - only what we want to expose (no password hash).
 */
public record PersonView(
        long personId,
        String firstName,
        String lastName,
        String emailAddress,
        String mobilePhoneNumber,
        LocalDate dateOfBirth,
        PersonType type
) {}