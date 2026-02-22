package com.taskflow.service.impl;

import com.taskflow.dto.LoginRequest;
import com.taskflow.dto.RegisterRequest;
import com.taskflow.exception.UnauthorizedException;
import com.taskflow.model.Role;
import com.taskflow.model.User;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.taskflow.security.JwtUtil;


/**
 * SOLID:
 * SRP - handles authentication logic only
 * DIP - depends on interfaces
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Registers a new user in the system.
     * @param request
     * Checks if the username already exists.
     * If it does, throws {@link UnauthorizedException}.
     * Otherwise, creates a new {@link User} with:
     * *   <ul>
     *      *     <li>BCrypt-hashed password</li>
     *      *     <li>Default role {@code ROLE_USER}</li>
     *      *     <li>Enabled status set to true</li>
     *      *   </ul>
     *      * - Saves the user in the repository.
     */

    @Override
    public void register(RegisterRequest request) {

        // Check if user already exists
        userRepository.findByUsername(request.getUsername())
                .ifPresent(user -> {
                    throw new UnauthorizedException("Username already exists");
                });

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword())) // BCrypt hashing
                .role(Role.ROLE_USER)
                .enabled(true)
                .build();

        userRepository.save(user);
    }
    /**
     * Authenticates a user and generates a JWT token.
     * <p>
     * - Looks up the user by username. <br>
     * - If not found, throws {@link UnauthorizedException}. <br>
     * - Validates the provided password against the stored hashed password. <br>
     * - If invalid, throws {@link UnauthorizedException}. <br>
     * - If valid, generates and returns a JWT token containing the username and role.
     *
     * @param request the login request containing username and password
     * @return a JWT token if authentication succeeds
     * @throws UnauthorizedException if the username does not exist or the password is invalid
     */
    @Override
    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }

        // Generate JWT token
        return jwtUtil.generateToken(user.getUsername(), user.getRole().name());
    }

}
