package com.footballapp.service;

import com.footballapp.model.Goal;
import com.footballapp.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GoalService {
    @Autowired
    private GoalRepository goalRepository;

    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }

    public Optional<Goal> getGoalById(Long id) {
        return goalRepository.findById(id);
    }

    public List<Goal> getGoalsByMatchId(Long matchId) {
        return goalRepository.findByMatchId(matchId);
    }

    public List<Goal> getGoalsByPlayerId(Long playerId) {
        return goalRepository.findByPlayerId(playerId);
    }

    public Goal saveGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    public void deleteGoal(Long id) {
        goalRepository.deleteById(id);
    }
}