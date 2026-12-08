package ie.dbs.eplayerscout.config;

import ie.dbs.eplayerscout.model.AppUser;
import ie.dbs.eplayerscout.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${ADMIN_PASSWORD}") String adminPassword,
            @Value("${SCOUT_PASSWORD}") String scoutPassword) {

        return args -> {

            // Create the default admin account
            if (!userRepository.existsByUsername("admin")) {

                AppUser admin = new AppUser();

                admin.setFullName("Administrator");
                admin.setUsername("admin");
                admin.setEmail("admin@example.invalid");
                admin.setPassword(passwordEncoder.encode(adminPassword));
                admin.setRole("ADMIN");
                admin.setEnabled(true);

                userRepository.save(admin);
            }

            // Create the default scout account
            if (!userRepository.existsByUsername("scout")) {

                AppUser scout = new AppUser();

                scout.setFullName("Scout");
                scout.setUsername("scout");
                scout.setEmail("scout@example.invalid");
                scout.setPassword(passwordEncoder.encode(scoutPassword));
                scout.setRole("SCOUT");
                scout.setEnabled(true);

                userRepository.save(scout);
            }
        };
    }
}