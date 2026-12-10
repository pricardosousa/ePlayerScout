
package ie.dbs.eplayerscout.service;

import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.repository.PlayerProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import ie.dbs.eplayerscout.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Optional;
@Service
public class PlayerProfileService {
    private static final Logger logger =
            LoggerFactory.getLogger(PlayerProfileService.class);
    private final PlayerProfileRepository repository;

    public PlayerProfileService(PlayerProfileRepository repository) {
        this.repository = repository;
    }

    // Get all players
    public List<PlayerProfile> findAll() {
        return repository.findAll();
    }

    // Find a player by ID
    public PlayerProfile findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player not found with ID: " + id));
    }// Find a player profile by its linked user account
    public Optional<PlayerProfile> findByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    // Check if a user already has a player profile
    public boolean existsByUserId(Long userId) {
        return repository.existsByUserId(userId);
    }

    // Create or update a player
    public PlayerProfile save(PlayerProfile player) {

        boolean isNew = player.getId() == null;

        PlayerProfile savedPlayer = repository.save(player);

        if (isNew) {
            logger.info("Player created successfully. ID: {}",
                    savedPlayer.getId());
        } else {
            logger.info("Player updated successfully. ID: {}",
                    savedPlayer.getId());
        }

        return savedPlayer;
    }

    // Delete a player
    public void deleteById(Long id) {

        repository.deleteById(id);

        logger.info("Player delete operation completed. ID: {}", id);
    }
    // Calculate the total number of matches
    public int calculateTotalMatches(PlayerProfile player) {
        return player.getWins() + player.getLosses();
    }

    // Calculate the player's win rate
    public double calculateWinRate(PlayerProfile player) {

        int totalMatches = calculateTotalMatches(player);

        if (totalMatches == 0) {
            return 0.0;
        }

        return (double) player.getWins() / totalMatches * 100;
    }
}
