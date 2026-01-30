package com.webtrak.auth.service;

import com.webtrak.auth.entity.Role;
import com.webtrak.auth.entity.User;
import com.webtrak.auth.enums.RoleType;
import com.webtrak.auth.enums.UserStatus;
import com.webtrak.auth.payload.AuthResponse;
import com.webtrak.auth.payload.CreateUserRequest;
import com.webtrak.auth.payload.LoginRequest;
import com.webtrak.auth.repository.RoleRepository;
import com.webtrak.auth.repository.UserRepository;
import com.webtrak.auth.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;

    public AuthResponse login(LoginRequest req) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getEmail(),
                            req.getPassword()
                    )
            );

            String token = jwtUtils.generateToken(
                    (UserDetails) auth.getPrincipal()
            );

            return new AuthResponse(token);

        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
            throw new RuntimeException("Invalid email or password");
        }
    }


    public User createUser(CreateUserRequest req) {
        try {
            User user = new User();
            user.setEmail(req.getEmail());
            user.setPassword(encoder.encode(req.getPassword()));
            user.setUserType(req.getUserType());
            user.setStatus(UserStatus.ACTIVE);

            Role role = roleRepo.findByName(RoleType.ROLE_EMPLOYEE)
                    .orElseThrow(() -> new RuntimeException("ROLE_EMPLOYEE not found"));

            user.getRoles().add(role);
            return userRepo.save(user);
        } catch (Exception e) {
            // Handle exception, log it, and maybe throw custom exception
            System.out.println("Error creating user: " + e.getMessage());
            throw new RuntimeException("Failed to create user: " + e.getMessage());
        }
    }
}

