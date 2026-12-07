package com.example.fittrack.core.model;

import com.example.fittrack.core.model.enums.GoalStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "goal")
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "goal_id")
    private Long goalId;

    // FK προς Client - ΟΧΙ unique, ένας client έχει πολλά goals
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_client_id")
    )
    private Client client;

    @NotNull
    @NotBlank
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", length = 1000)
    private String description;

    @NotNull
    @Column(name = "target_date")
    private LocalDate targetDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private GoalStatus status;

    @NotNull
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // =============== Lifecycle ===============
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }

    // =============== Constructors ===============
    public Goal() {
    }

    public Goal(Client client, String title, String description, GoalStatus status) {
        this.client = client;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    // =============== Getters & Setters ===============
    public Long getGoalId() {
        return goalId;
    }

    public void setGoalId(Long goalId) {
        this.goalId = goalId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

    public GoalStatus getStatus(){ return this.status; }

    public void setStatus(GoalStatus status){ this.status = status; }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    // =============== toString (χωρίς ολόκληρο το client για να μη γίνει lazy load / loop) ===============
    @Override
    public String toString() {
        return "Goal{" +
                "goalId=" + goalId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status= " + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}