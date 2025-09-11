// src\main\java\com\adelahmadi\springit\service\UserService.java
package com.adelahmadi.springit.service;

import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.adelahmadi.springit.domain.User;
import com.adelahmadi.springit.dto.RegisterRequest;
import com.adelahmadi.springit.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.transaction.Transactional;

@Service
@lombok.RequiredArgsConstructor // generates constructor for all final fields
public class UserService {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(UserService.class);

    // repositories & services
    private final UserRepository userRepository; // for CRUD operations on User
    private final RoleService roleService; // for managing user roles
    private final PasswordEncoder passwordEncoder; // for encoding user passwords
    private final MailService mailService; // for sending emails

    // Register a new user with the provided registration details
    @Transactional // Ensure atomic operation
    public User register(RegisterRequest registerRequest) {
        String email = registerRequest.getEmail().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = new User();
        user.setEmail(email);
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setAlias(registerRequest.getAlias());

        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        user.setEnabled(false);
        user.setActivationCode(UUID.randomUUID().toString());

        user.addRole(roleService.findByName("ROLE_USER").getName());

        User saved = userRepository.save(user);

        sendActivationEmail(saved);

        return saved;
    }

    // Save or update a user entity
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Save multiple users in a single transaction
    @Transactional
    public void saveUsers(User... users) {
        for (User user : users) {
            logger.info("Saving User: {}", user.getEmail());
            userRepository.save(user);
        }
    }

    // Send activation email to the user
    public void sendActivationEmail(User user) {
        mailService.sendActivationEmail(user);
    }

    // Send welcome email to the user
    public void sendWelcomeEmail(User user) {
        mailService.sendWelcomeEmail(user);
    }

    // Count total number of users
    public long count() {
        return userRepository.count();
    }

    // Find a user by email and activation code
    public Optional<User> findByEmailAndActivationCode(String email, String activationCode) {
        return userRepository.findByEmailAndActivationCode(email, activationCode);
    }

    // Check if a user exists by email
    public boolean existsByEmail(String userEmail) {
        return userRepository.existsByEmail(userEmail.trim().toLowerCase(Locale.ROOT));
    }

    // Find a user by email
    public Optional<User> findByEmail(String userEmail) {
        return userRepository.findByEmail(userEmail.toLowerCase(Locale.ROOT));
    }

}
