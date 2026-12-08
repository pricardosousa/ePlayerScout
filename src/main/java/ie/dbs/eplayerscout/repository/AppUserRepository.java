package ie.dbs.eplayerscout.repository;

import ie.dbs.eplayerscout.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // Find a user by username
    Optional<AppUser> findByUsername(String username);

    // Find a user by email
    Optional<AppUser> findByEmail(String email);

    // Check if a username already exists
    boolean existsByUsername(String username);

    // Check if an email already exists
    boolean existsByEmail(String email);
}