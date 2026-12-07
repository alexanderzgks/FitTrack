package com.example.fittrack.core.model;

import com.example.fittrack.core.model.enums.Speciality;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "trainer")
public class Trainer {

    @Id
    private Long id;

    // PK και FK προς Person (1-1)
    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "trainer_id",
            foreignKey = @ForeignKey(name = "fk_trainer_person")
    )
    private Person person;

    @NotBlank
    @NotNull
    @Size(max = 2000)
    @Column(name = "bio", length = 2000)
    private String bio;

    @NotBlank
    @NotNull
    @Size(max = 100)
    @Column(name = "city", length = 100)
    private String city;

    @NotNull
    @PositiveOrZero
    @Column(name = "years_experience")
    private Integer yearsExperience;

    // Πίνακας trainer_speciality: PK (trainer_id, speciality)
    //Αποθηκεύει τις ειδικότητες ενός trainer σε ξεχωριστό πίνακα, χωρίς να χρειάζεται δικό του entity.
    @ElementCollection(fetch = FetchType.LAZY) // αυτό είναι μια συλλογή από απλές τιμές (όχι entities), αποθήκευσέ τες σε δικό τους πίνακα
    @CollectionTable( // @CollectionTable(name = "trainer_speciality"): το όνομα του πίνακα.
            name = "trainer_speciality",
            joinColumns = @JoinColumn(name = "trainer_id"),
            foreignKey = @ForeignKey(name = "fk_trainer_speciality_trainer")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "speciality", nullable = false, length = 50)
    private Set<Speciality> specialities = new HashSet<>();

    @OneToMany(mappedBy = "trainer", fetch = FetchType.LAZY)
    private List<WorkoutPlan> workoutPlan= new ArrayList<>();

    // =============== Constructors ===============
    protected Trainer() {
        // απαιτείται από το JPA
    }

    public Trainer(Person person) {
        this.person = person;
    }

    // =============== Helpers ===============
    public void addSpeciality(Speciality speciality) {
        specialities.add(speciality);
    }

    public void removeSpeciality(Speciality speciality) {
        specialities.remove(speciality);
    }

    // =============== Getters / Setters ===============
    public Long getId() { return id; }

    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Integer getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(Integer yearsExperience) { this.yearsExperience = yearsExperience; }

    public Set<Speciality> getSpecialities() { return specialities; }

    public List<WorkoutPlan> getWorkoutPlans() { return workoutPlan; }

    // =============== toString ===============
    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", yearsExperience=" + yearsExperience +
                '}';
    }
}