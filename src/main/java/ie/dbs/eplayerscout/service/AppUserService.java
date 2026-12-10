package ie.dbs.eplayerscout.service;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // List all registered users
    public List<AppUser> findAll() {
        return userRepository.findAll();
    }

    // Check if a username already exists
    public boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    // Check if an email already exists
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Register a new player account
    public AppUser registerUser(AppUser user) {
        return createUser(user, "PLAYER");
    }

    // Create a new scout account
    public AppUser createScout(AppUser user) {
        return createUser(user, "SCOUT");
    }

    // Validate and save a new user
    private AppUser createUser(AppUser user, String role) {

        if (usernameExists(user.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (emailExists(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        user.setId(null);
        user.setRole(role);
        user.setEnabled(true);

        user.setPassword(
                passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }
}