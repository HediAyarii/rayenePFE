package com.dev.crm.config.migration;

import com.dev.crm.domain.user.Role;
import com.dev.crm.domain.user.User;
import com.dev.crm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {

            log.info("Initialize Admin user");

            Long adminId = 1L;
            String adminEmail = "admin@crmtech.com";
            String adminPassword = "admin123";

            if (userRepository.findById(adminId).isEmpty()) {
                User admin = User.builder()
                        .id(adminId)
                        .firstName("admin")
                        .lastName("admin")
                        .email(adminEmail)
                        .password(bCryptPasswordEncoder.encode(adminPassword))
                        .role(Role.ADMIN)
                        .enabled(true)
                        .build();
                userRepository.save(admin);
            }

        };
    }

}
