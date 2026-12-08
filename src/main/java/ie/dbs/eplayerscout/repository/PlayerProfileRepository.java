
package ie.dbs.eplayerscout.repository;

import ie.dbs.eplayerscout.model.PlayerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerProfileRepository
        extends JpaRepository<PlayerProfile, Long> {

}
