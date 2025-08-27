package com.dev.crm.web.rest;

import com.dev.crm.domain.user.Role;
import com.dev.crm.domain.user.User;
import com.dev.crm.model.request.user.CreateClientRequest;
import com.dev.crm.model.request.user.UpdateClientRequest;
import com.dev.crm.service.core.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@Tag(name = "User service", description = "User service API")
public class UserResource {

    private final UserService userService;

    @PostMapping("/client")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','SALES_AGENT')")
    public ResponseEntity<User> createClient(@Valid @RequestBody CreateClientRequest request) {
        User savedUser = userService.createClient(request);
        return ResponseEntity.ok().body(savedUser);
    }

    @PutMapping("/client/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','SALES_AGENT')")
    public ResponseEntity<User> updateClient(@PathVariable Long id, @Valid @RequestBody UpdateClientRequest request) {
        User updatedUser = userService.updateClient(id, request);
        return ResponseEntity.ok().body(updatedUser);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @GetMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','TECH_AGENT','SALES_AGENT')")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok().body(user);
    }

    @GetMapping("/")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','TECH_AGENT','SALES_AGENT')")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok().body(users);
    }

    @GetMapping("/role/{role}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','TECH_AGENT','SALES_AGENT')")
    public ResponseEntity<List<User>> getAllUsersByRole(@PathVariable Role role) {
        List<User> users = userService.getAllUsersByRole(role);
        return ResponseEntity.ok().body(users);
    }

} 