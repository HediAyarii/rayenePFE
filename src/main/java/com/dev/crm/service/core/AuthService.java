package com.dev.crm.service.core;

import com.dev.crm.domain.user.Role;
import com.dev.crm.domain.user.User;
import com.dev.crm.exception.UserAlreadyExistException;
import com.dev.crm.exception.ForbiddenException;
import com.dev.crm.exception.UnauthorizedException;
import com.dev.crm.model.request.auth.AuthenticationRequest;
import com.dev.crm.model.response.auth.AuthenticationResponse;
import com.dev.crm.model.request.user.CreateClientRequest;
import com.dev.crm.repository.UserRepository;
import com.dev.crm.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtService jwtService;


    public AuthenticationResponse login(AuthenticationRequest authenticationRequest) {
        log.info("Attempting to log in user: {}", authenticationRequest.getEmail());
        User user = userRepository.findByEmailIgnoreCase(authenticationRequest.getEmail())
                .orElseThrow(() -> new UnauthorizedException("invalid_login"));
        if (!user.isEnabled())
            throw new ForbiddenException("account_disabled");
        if (!bCryptPasswordEncoder.matches(authenticationRequest.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("invalid_password");
        }
        var token = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(token)
                .user(user)
                .build();
    }

    public AuthenticationResponse signup(CreateClientRequest request) {
        userRepository.findByEmailIgnoreCase(request.getEmail()).ifPresent(u -> {
            throw new UserAlreadyExistException(List.of("email"));
        });
        User newUser = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .password(bCryptPasswordEncoder.encode(request.getPassword()))
                .role(Role.CLIENT)
                .enabled(true)
                .build();
        User saved = userRepository.save(newUser);
        var token = jwtService.generateToken(saved);
        return AuthenticationResponse.builder()
                .token(token)
                .user(saved)
                .build();
    }

}