package com.example.bank.auth.service;

import org.springframework.security.authentication.AuthenticationManager;
import lombok.RequiredArgsConstructor;
import com.example.bank.auth.dto.AuthRequest;
import com.example.bank.auth.dto.AuthResponse;
import com.example.bank.auth.dto.RegisterRequest;
import com.example.bank.auth.entity.Role;
import com.example.bank.auth.service.JwtService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.bank.auth.entity.User;
import com.example.bank.auth.repository.UserRepository;
import com.example.bank.auth.security.JwtUtil;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {

        if (repository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(request.getRole() == null ? Role.ROLE_USER : request.getRole());

        repository.save(user);
    }

    public AuthResponse login(AuthRequest request) {

        Authentication authentication =
                authManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()));

        UserDetails user =
                (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(user);

        return new AuthResponse(token);
    }
}
