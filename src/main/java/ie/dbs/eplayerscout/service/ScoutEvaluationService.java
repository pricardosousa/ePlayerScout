package ie.dbs.eplayerscout.service;

import ie.dbs.eplayerscout.model.ScoutEvaluation;
import ie.dbs.eplayerscout.repository.ScoutEvaluationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import ie.dbs.eplayerscout.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class ScoutEvaluationService {

    private final ScoutEvaluationRepository evaluationRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(ScoutEvaluationService.class);

    public ScoutEvaluationService(
            ScoutEvaluationRepository evaluationRepository) {
        this.evaluationRepository = evaluationRepository;
    }

    // Get all evaluations
    public List<ScoutEvaluation> findAll() {
        return evaluationRepository.findAll();
    }

    // Get evaluations by player ID
    public List<ScoutEvaluation> findByPlayerId(Long playerId) {
        return evaluationRepository.findByPlayerId(playerId);
    }

    // Get an evaluation by ID
    public ScoutEvaluation findById(Long id) {
        return evaluationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Evaluation not found with ID: " + id));
    }

    // Save or update an evaluation
    public ScoutEvaluation save(ScoutEvaluation evaluation) {

        boolean isNew = evaluation.getId() == null;

        ScoutEvaluation savedEvaluation =
                evaluationRepository.save(evaluation);

        if (isNew) {
            logger.info("Evaluation created successfully. ID: {}",
                    savedEvaluation.getId());
        } else {
            logger.info("Evaluation updated successfully. ID: {}",
                    savedEvaluation.getId());
        }

        return savedEvaluation;
    }

    // Delete an evaluation
    public void deleteById(Long id) {

        evaluationRepository.deleteById(id);

        logger.info("Evaluation delete operation completed. ID: {}", id);
    }
    // Calculate average technical skill
    public double calculateAverageTechnicalSkill(Long playerId) {
        return findByPlayerId(playerId).stream()
                .mapToInt(ScoutEvaluation::getTechnicalSkill)
                .average()
                .orElse(0.0);
    }

    // Calculate average teamwork
    public double calculateAverageTeamwork(Long playerId) {
        return findByPlayerId(playerId).stream()
                .mapToInt(ScoutEvaluation::getTeamwork)
                .average()
                .orElse(0.0);
    }

    // Calculate average communication
    public double calculateAverageCommunication(Long playerId) {
        return findByPlayerId(playerId).stream()
                .mapToInt(ScoutEvaluation::getCommunication)
                .average()
                .orElse(0.0);
    }
    // Calculate the player's overall rating
    public double calculateOverallRating(Long playerId) {

        double technicalSkill = calculateAverageTechnicalSkill(playerId);
        double teamwork = calculateAverageTeamwork(playerId);
        double communication = calculateAverageCommunication(playerId);

        return (technicalSkill + teamwork + communication) / 3;
    }
}