package ie.dbs.eplayerscout.repository;

import ie.dbs.eplayerscout.model.ScoutEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoutEvaluationRepository
        extends JpaRepository<ScoutEvaluation, Long> {

    List<ScoutEvaluation> findByPlayerId(Long playerId);
}