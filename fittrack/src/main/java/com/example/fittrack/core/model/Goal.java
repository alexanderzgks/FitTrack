package com.example.fittrack.core.model;

import jakarta.persistence.*;

import java.time.Instant;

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

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", length = 1000)
    private String description;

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

    public Goal(Client client, String title, String description) {
        this.client = client;
        this.title = title;
        this.description = description;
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
                ", createdAt=" + createdAt +
                '}';
    }
}