package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.Goal;
import com.example.fittrack.core.model.enums.GoalStatus;
import com.example.fittrack.core.repository.GoalRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Καμία κλάση δεν μπορεί να την κάνει extends
@Component
public final class FakeGoal {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakeGoal.class);

    private final GoalRepository goalRepository;

    public FakeGoal(GoalRepository goalRepository){
        this.goalRepository = goalRepository;
    }

    public void create(List<Client> clients){
        List<Goal> goalList = new ArrayList<>();
        for(Client client : clients){
            Goal goal = new Goal();
            goal.setGoalId(null);
            goal.setClient(client);
            goal.setTitle("fake");
            goal.setDescription("fake fake fake");
            goal.setStatus(GoalStatus.WORKING_ON);
            goal.setTargetDate(LocalDate.now().plusMonths(3));
            goalList.add(goal);
        }
        goalRepository.saveAll(goalList);

        LOGGER.info("Fake Goals have been Created");
    }
}
