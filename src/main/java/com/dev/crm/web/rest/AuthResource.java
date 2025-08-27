package com.dev.crm.web.rest;

import com.dev.crm.model.request.auth.AuthenticationRequest;
import com.dev.crm.model.response.auth.AuthenticationResponse;
import com.dev.crm.service.core.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.dev.crm.model.request.user.CreateClientRequest;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Authentication service", description = "Authentication service API")
public class AuthResource {

    private final AuthService authService;

    @Operation(summary = "Login")
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@Valid @RequestBody AuthenticationRequest authenticationRequest) {
        AuthenticationResponse loginResponse = authService.login(authenticationRequest);
        return ResponseEntity.ok().body(loginResponse);
    }

    @Operation(summary = "Signup")
    @PostMapping("/signup")
    public ResponseEntity<AuthenticationResponse> signup(@Valid @RequestBody CreateClientRequest request) {
        AuthenticationResponse signupResponse = authService.signup(request);
        return ResponseEntity.ok().body(signupResponse);
    }

}
