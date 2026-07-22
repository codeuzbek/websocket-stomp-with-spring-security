package dasturlash.uz.config;

import dasturlash.uz.entity.ProfileEntity;
import dasturlash.uz.entity.enums.ProfileRole;
import dasturlash.uz.repository.ProfileRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Runs once on application startup and seeds the database with two default
 * users when they are not already present.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(ProfileRepository profileRepository, PasswordEncoder passwordEncoder) {
        this.profileRepository = profileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createDefaultProfile("Admin", "Adminov", "admin", "admin123", ProfileRole.ROLE_ADMIN);
        createDefaultProfile("User", "Userov", "user", "user123", ProfileRole.ROLE_USER);
    }

    private void createDefaultProfile(String name, String surname, String username, String rawPassword, ProfileRole role) {
        if (profileRepository.existsByUsername(username)) {
            log.info("Default profile '{}' already present, skipping insert", username);
            return;
        }

        ProfileEntity profile = new ProfileEntity();
        profile.setName(name);
        profile.setSurname(surname);
        profile.setUsername(username);
        profile.setPassword(passwordEncoder.encode(rawPassword));
        profile.setRole(role);

        profileRepository.save(profile);
        log.info("Inserted default profile '{}'", username);
    }
}
