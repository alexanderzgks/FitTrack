package com.example.fittrack.core.model;

import com.example.fittrack.core.model.Goal;
import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.enums.FitnessLevel;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "client",
        uniqueConstraints = {
                // Ένα Person δεν μπορεί να έχει δύο Client εγγραφές
                @UniqueConstraint(name = "uk_client_person_id", columnNames = "person_id")
        }
)
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "client_id")
    private Long clientId;

    // FK προς Person - μοναδικό (1-1)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "person_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_person_id")
    )
    private Person person;


    @Column(name = "height")
    private Double height;

    @Enumerated(EnumType.STRING)
    @Column(name = "fitness_level")
    private FitnessLevel fitnessLevel;


    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    private List<Goal> goals = new ArrayList<>();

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
