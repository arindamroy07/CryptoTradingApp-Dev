package com.arindam.cryptoTrading.service;

import com.arindam.cryptoTrading.domain.USER_ROLE;
import com.arindam.cryptoTrading.model.User;
import com.arindam.cryptoTrading.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializationComponent implements CommandLineRunner {
    private final UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public DataInitializationComponent(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        initializeAdminUser();
    }

    private void initializeAdminUser() {
        String adminUsername = "arindamroysignore@gmail.com";
        if (userRepository.findByEmail(adminUsername)==null) {
            User adminUser = new User();
            adminUser.setPassword(passwordEncoder.encode("9831510986"));
            adminUser.setFullName("Arindam Roy");
            adminUser.setEmail(adminUsername);
            adminUser.setRole(USER_ROLE.ROLE_ADMIN);
            User admin = userRepository.save(adminUser);
        }
    }
}
