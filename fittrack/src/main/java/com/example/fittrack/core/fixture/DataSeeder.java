package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.Person;
import com.example.fittrack.core.model.Trainer;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FakePerson fakePerson;
    private final FakeClient fakeClient;
    private final FakeGoal fakeGoal;
    private final FakeTrainer fakeTrainer;
    private final FakeWorkoutPlan fakeWorkoutPlan;
    private final FakeProgressEntry fakeProgressEntry;

    public DataSeeder(FakePerson fakePerson,
                      FakeClient fakeClient,
                      FakeGoal fakeGoal,
                      FakeTrainer fakeTrainer,
                      FakeWorkoutPlan fakeWorkoutPlan,
                      FakeProgressEntry fakeProgressEntry) {
        this.fakePerson = fakePerson;
        this.fakeClient = fakeClient;
        this.fakeGoal = fakeGoal;
        this.fakeTrainer = fakeTrainer;
        this.fakeWorkoutPlan = fakeWorkoutPlan;
        this.fakeProgressEntry = fakeProgressEntry;
    }

    @Override
    @Transactional
    public void run(String... args) {
        List<Person> people = fakePerson.run();

        // Clients -> Goals, Progress Entries
        List<Client> clients = fakeClient.created(people);
        fakeGoal.create(clients);
        fakeProgressEntry.create(clients);

        // Trainers -> Workout Plans
        List<Trainer> trainers = fakeTrainer.create(people);
        fakeWorkoutPlan.create(trainers);
    }
}
