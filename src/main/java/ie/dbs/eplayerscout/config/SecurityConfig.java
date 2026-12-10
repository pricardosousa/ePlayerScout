package ie.dbs.eplayerscout.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {

    // Password encryption
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Security configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.authorizeHttpRequests(auth -> auth

                        .requestMatchers("/css/**", "/images/**").permitAll()

                        .requestMatchers("/register").permitAll()

                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        .requestMatchers("/my-profile", "/my-profile/**").hasRole("PLAYER")

                        .requestMatchers("/players/new").hasRole("ADMIN")

                        .requestMatchers("/players/*/edit").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/players/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/evaluations/delete/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/players/**", "/evaluations/**")
                        .hasAnyRole("ADMIN", "SCOUT")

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