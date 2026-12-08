package ie.dbs.eplayerscout.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class SecurityConfig {

    // Configure password hashing
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Create users with different roles
    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder,
            @Value("${ADMIN_PASSWORD}") String adminPassword,
            @Value("${SCOUT_PASSWORD}") String scoutPassword) {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        UserDetails scout = User.builder()
                .username("scout")
                .password(passwordEncoder.encode(scoutPassword))
                .roles("SCOUT")
                .build();

        return new InMemoryUserDetailsManager(admin, scout);
    }

    // Configure application security
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // Public resources
                        .requestMatchers("/css/**").permitAll()

                        // Player management - ADMIN only
                        .requestMatchers("/players/new").hasRole("ADMIN")
                        .requestMatchers("/players/*/edit").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/players/**")
                        .hasRole("ADMIN")

                        // Delete evaluations - ADMIN only
                        .requestMatchers("/evaluations/delete/**")
                        .hasRole("ADMIN")

                        // Player and evaluation access
                        .requestMatchers("/players/**", "/evaluations/**")
                        .hasAnyRole("ADMIN", "SCOUT")

                        // All other requests require authentication
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}