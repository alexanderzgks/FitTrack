package com.example.fittrack.core.model;

import com.example.fittrack.core.model.enums.FitnessLevel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "client")
// Το client_id είναι ταυτόχρονα PK και FK προς person (@MapsId), οπότε είναι ήδη μοναδικό ανά Person
public class Client {

    @Id
    private Long clientId;

    // FK προς Person - μοναδικό (1-1)
    @MapsId // το id μου είναι το ίδιο με το ID του person
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_id",
            nullable = false,
            /* CONSTRAINT fk_client_person
            *  FOREIGN KEY (client_id) REFERENCES person(person_id)
            *  φτιάξε έναν κανόνα με όνομα fk_client_person, που λέει ότι κάθε τιμή του client_id πρέπει να υπάρχει στο person.person_id
            * */
            foreignKey = @ForeignKey(name = "fk_client_person")
    )
    private Person person;

    @NotNull
    @Column(name = "height")
    private Double height;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "fitness_level")
    private FitnessLevel fitnessLevel;

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    private List<Goal> goals = new ArrayList<>();

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    private List<ProgressEntry> progressEntries = new ArrayList<>();

    // =============== Constructors ===============
    public Client() {
    }

    public Client(Person person, Double height, FitnessLevel fitnessLevel) {
        this.person = person;
        this.height = height;
        this.fitnessLevel = fitnessLevel;
    }

    // =============== Getters & Setters ===============
    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public FitnessLevel getFitnessLevel() {
        return fitnessLevel;
    }

    public void setFitnessLevel(FitnessLevel fitnessLevel) {
        this.fitnessLevel = fitnessLevel;
    }

    public List<ProgressEntry> getProgressEntries(){ return this.progressEntries = progressEntries; }

    public void setProgressEntries(List<ProgressEntry> progressEntries){ this.progressEntries = progressEntries; }

    public List<Goal> getGoals() {
        return goals;
    }

    public void setGoals(List<Goal> goals) {
        this.goals = goals;
    }


    // =============== toString (χωρίς person και goals για να μη γίνει lazy load / loop) ===============
    @Override
    public String toString() {
        return "Client{" +
                "clientId=" + clientId +
                ", height=" + height +
                ", fitnessLevel=" + fitnessLevel +
                '}';
    }
}
