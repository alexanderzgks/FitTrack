package com.example.fittrack.core.model;

import com.example.fittrack.core.model.enums.WorkoutStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "workout_plan")
public class WorkoutPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workout_plan_id")
    private Long id;

    // FK προς Trainer (ένας trainer, πολλά plans)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "trainer_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_workout_plan_trainer")
    )
    private Trainer trainer;

    @NotBlank
    @Size(max = 150)
    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Size(max = 2000)
    @Column(name = "description", length = 2000)
    private String description;

    @Size(max = 2000)
    @Column(name = "trainer_notes", length = 2000)
    private String trainerNotes;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WorkoutStatus status;

    // =============== Lifecycle ===============
    @PrePersist
    protected void onCreate() {
        if (status == null) {
            status = WorkoutStatus.DRAFT;
        }
    }

    // =============== Constructors ===============
    protected WorkoutPlan() {
        // απαιτείται από το JPA
    }

    public WorkoutPlan(Trainer trainer, String title, String description) {
        this.trainer = trainer;
        this.title = title;
        this.description = description;
    }

    // =============== Getters / Setters ===============
    public Long getId() { return id; }

    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTrainerNotes() { return trainerNotes; }
    public void setTrainerNotes(String trainerNotes) { this.trainerNotes = trainerNotes; }

    public WorkoutStatus getStatus() { return status; }
    public void setStatus(WorkoutStatus status) { this.status = status; }

    // =============== toString ===============
    @Override
    public String toString() {
        return "WorkoutPlan{" +
                "id=" + id +
                ", trainerId=" + (trainer != null ? trainer.getId() : null) +
                ", title='" + title + '\'' +
                ", status=" + status +
                '}';
    }
}