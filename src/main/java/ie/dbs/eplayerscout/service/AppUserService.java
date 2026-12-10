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
    // Find a registered user by ID
    public AppUser findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));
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
    }// Reset a registered user's password
    public void resetPassword(Long id, String newPassword) {

        AppUser user = findById(id);

        // Prevent administrator password resets through this feature
        if ("ADMIN".equals(user.getRole())) {
            throw new IllegalArgumentException(
                    "Administrator passwords cannot be reset here");
        }

        // Validate the new password
        if (newPassword == null || newPassword.isBlank()
                || newPassword.length() < 8
                || newPassword.getBytes(
                java.nio.charset.StandardCharsets.UTF_8).length > 72) {

            throw new IllegalArgumentException(
                    "Password must have at least 8 characters and a maximum of 72 bytes");
        }

        // Hash the new password before saving
        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);
    }
}