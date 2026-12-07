package com.example.fittrack.core.repository;

import com.example.fittrack.core.model.Goal;
import com.example.fittrack.core.model.enums.GoalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GoalRepository extends JpaRepository<Goal, Long> {

    List<Goal> findAllByClient_ClientId(final Long clientId);

    List<Goal> findAllByClient_ClientIdAndStatus(final Long clientId, final GoalStatus status);

    List<Goal> findAllByClient_ClientIdOrderByCreatedAtDesc(final Long clientId);

    long countByClient_ClientIdAndStatus(final Long clientId, final GoalStatus status);
}
