package com.billing.billing_api.config;

import com.billing.billing_api.entity.Role;
import com.billing.billing_api.entity.User;
import com.billing.billing_api.repository.RoleRepository;
import com.billing.billing_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
@Profile("local")
public class LocalAdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.security.default-admin-username:admin}")
    private String defaultUsername;

    @Value("${app.security.default-admin-password:admin123}")
    private String defaultPassword;

    public LocalAdminSeeder(UserRepository userRepository,
                            RoleRepository roleRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.existsByUsername(defaultUsername)) {
            return;
        }

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(
                        Role.builder().name("ADMIN").build()
                ));

        User admin = User.builder()
                .username(defaultUsername)
                .password(passwordEncoder.encode(defaultPassword))
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .roles(Set.of(adminRole))
                .build();

        userRepository.save(admin);
    }
}
