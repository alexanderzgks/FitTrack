package com.example.fittrack.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "progress_entry")
public class ProgressEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "progress_entry_id")
    private Long id;

    // FK προς Client (πολλά entries ανά client)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_progress_entry_client")
    )
    private Client client;

    @Column(name = "entry_date", nullable = false)
    private LocalDate date;

    @Positive
    @Column(name = "weight")
    private Double weight;

    @PositiveOrZero
    @DecimalMax("200.0")
    @Column(name = "body_fat")
    private Double bodyFat;

    @Size(max = 1000)
    @Column(name = "notes", length = 1000)
    private String notes;

    // =============== Lifecycle ===============
    @PrePersist
    protected void onCreate() {
        if (date == null) {
            date = LocalDate.now();
        }
    }

    // =============== Constructors ===============
    protected ProgressEntry() {
        // απαιτείται από το JPA
    }

    public ProgressEntry(Client client, LocalDate date, Double weight, Double bodyFat) {
        this.client = client;
        this.date = date;
        this.weight = weight;
        this.bodyFat = bodyFat;
    }

    // =============== Getters / Setters ===============
    public Long getId() { return id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Double getBodyFat() { return bodyFat; }
    public void setBodyFat(Double bodyFat) { this.bodyFat = bodyFat; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "ProgressEntry{" +
                "id=" + id +
                ", clientId=" + (client != null ? client.getClientId() : null) +
                ", date=" + date +
                ", weight=" + weight +
                ", bodyFat=" + bodyFat +
                ", notes='" + notes + '\'' +
                '}';
    }
}