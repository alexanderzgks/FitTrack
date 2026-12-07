package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.ProgressEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProgressEntryRepository extends JpaRepository<ProgressEntry, Long> {

    List<ProgressEntry> findAllByClient_ClientIdOrderByDateAsc(final Long clientId);

    List<ProgressEntry> findAllByClient_ClientIdAndDateBetweenOrderByDateAsc(final Long clientId,
                                                                             final LocalDate from,
                                                                             final LocalDate to);

    // Η πιο πρόσφατη μέτρηση του client
    Optional<ProgressEntry> findFirstByClient_ClientIdOrderByDateDesc(final Long clientId);
}
