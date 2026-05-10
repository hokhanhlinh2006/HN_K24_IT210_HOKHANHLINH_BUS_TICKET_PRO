package project.bus_ticket_pro.config;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import project.bus_ticket_pro.model.entity.Role;
import project.bus_ticket_pro.model.entity.User;
import project.bus_ticket_pro.model.entity.UserProfile;
import project.bus_ticket_pro.repository.UserProfileRepository;
import project.bus_ticket_pro.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Initialize Admin
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            UserProfile adminProfile = new UserProfile();
            adminProfile.setFullName("Administrator");
            adminProfile.setPhone("0988888888");
            adminProfile.setEmail("admin@buspro.com");
            adminProfile.setUser(admin);
            userProfileRepository.save(adminProfile);
        }

        // Initialize Staff
        if (!userRepository.existsByUsername("staff")) {
            User staff = new User();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("123456"));
            staff.setRole(Role.STAFF);
            userRepository.save(staff);

            UserProfile staffProfile = new UserProfile();
            staffProfile.setFullName("Bus Staff");
            staffProfile.setPhone("0977777777");
            staffProfile.setEmail("staff@buspro.com");
            staffProfile.setUser(staff);
            userProfileRepository.save(staffProfile);
        }
    }
}