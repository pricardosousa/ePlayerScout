
package ie.dbs.eplayerscout.repository;

import ie.dbs.eplayerscout.model.PlayerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PlayerProfileRepository
        extends JpaRepository<PlayerProfile, Long> {
    // Find a player profile by its linked user account
    Optional<PlayerProfile> findByUserId(Long userId);

    // Check if a user already has a player profile
    boolean existsByUserId(Long userId);
}
