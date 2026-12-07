package com.example.fittrack.core.model;

import com.example.fittrack.core.model.enums.PersonType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "person",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_person_email_address", columnNames = "email_address"),
                @UniqueConstraint(name = "uk_person_mobile_phone_number", columnNames = "mobile_phone_number")
        }
)
@SQLDelete(sql = "UPDATE person SET is_active = false WHERE person_id = ?")
@SQLRestriction("is_active = true") // SELECT * FROM client WHERE is_active = true κάθε φορά που η hibernate κάνει find προσθέτει και το where is_active = true
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "person_id")
    private Long personId;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Email
    @Column(name = "email_address", nullable = false, length = 100)
    private String emailAddress;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "mobile_phone_number", length = 100)
    private String mobilePhoneNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "person_type", nullable = false)
    private PersonType type;

    @NotNull
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @NotNull
    @NotBlank
    @Size(min=8 ,max = 255)
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    // Soft delete - αν θέλω ένας χρήστης να απενεργοποιήση τον λογαριασμό του αντί να τον διαγράψω όλα τα δεδομένα
    // απλά βάζω μια Boolean τιμή οπότε να είναι false δεν τον κοιτάζω κάν στις αναζητήσεις των user
    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @NotNull
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // =============== Lifecycle ===============
    @PrePersist // Τρέξε αυτή την μέθοδο πριν κάνεις insert
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }

    // =============== Constructors ===============
    public Person() {
    }

    public Person(String firstName,
                  String lastName,
                  String emailAddress,
                  String mobilePhoneNumber,
                  LocalDate dateOfBirth,
                  PersonType type,
                  String passwordHash) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
        this.mobilePhoneNumber = mobilePhoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.type = type;
        this.passwordHash = passwordHash;
        this.isActive = true;
    }

    // =============== Getters & Setters ===============
    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getMobilePhoneNumber() {
        return mobilePhoneNumber;
    }

    public void setMobilePhoneNumber(String mobilePhoneNumber) {
        this.mobilePhoneNumber = mobilePhoneNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public PersonType getType() {
        return type;
    }

    public void setType(PersonType type) {
        this.type = type;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Boolean getIsActive(){ return this.isActive; }

    public void setIsActive(Boolean isActive){ this.isActive = isActive; }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    // =============== toString (χωρίς passwordHash) ===============
    @Override
    public String toString() {
        return "Person{" +
                "personId=" + personId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", emailAddress='" + emailAddress + '\'' +
                ", mobilePhoneNumber='" + mobilePhoneNumber + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", type=" + type +
                ", isActive= " + isActive +
                ", createdAt=" + createdAt +
                '}';
    }
}