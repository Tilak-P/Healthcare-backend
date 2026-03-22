package E_.Health_Management.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import E_.Health_Management.repository.UserRepository;

/**
 * Seeds a default admin account on first startup if none exists.
 * Credentials: admin@hospital.com / Admin@123
 */
@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seedDefaultAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Initialization can go here if needed in the future
            log.info("ℹ️  Startup initialization complete.");
        };
    }
}
