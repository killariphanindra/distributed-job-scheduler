package com.scheduler.distributed_job_scheduler.service;

import com.scheduler.distributed_job_scheduler.dto.RegisterRequest;
import com.scheduler.distributed_job_scheduler.entity.Role;
import com.scheduler.distributed_job_scheduler.entity.User;
import com.scheduler.distributed_job_scheduler.repository.UserRepository;
import com.scheduler.distributed_job_scheduler.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);

        return "User Registered Successfully";
    }
    public String login(String email, String password) {

        String normalizedEmail = email.trim();
        User user = userRepository.findByEmail(normalizedEmail).orElse(null);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return jwtService.generateToken(user.getEmail());
    }

}