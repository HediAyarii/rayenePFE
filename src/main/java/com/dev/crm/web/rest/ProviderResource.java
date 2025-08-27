package com.dev.crm.web.rest;

import com.dev.crm.domain.provider.Provider;
import com.dev.crm.model.request.provider.CreateProviderRequest;
import com.dev.crm.model.request.provider.UpdateProviderRequest;
import com.dev.crm.service.core.ProviderService;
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
@RequestMapping("/api/providers")
@Tag(name = "Provider service", description = "Provider service API")
public class ProviderResource {

    private final ProviderService providerService;

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Provider> createProvider(@Valid @RequestBody CreateProviderRequest request) {
        Provider savedProvider = providerService.createProvider(request);
        return ResponseEntity.ok().body(savedProvider);
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Provider> updateProvider(@PathVariable Long id, @Valid @RequestBody UpdateProviderRequest request) {
        Provider updatedProvider = providerService.updateProvider(id, request);
        return ResponseEntity.ok().body(updatedProvider);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProvider(@PathVariable Long id) {
        providerService.deleteProvider(id);
    }

    @GetMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','TECH_AGENT','SALES_AGENT')")
    public ResponseEntity<Provider> getProviderById(@PathVariable Long id) {
        Provider provider = providerService.getProviderById(id);
        return ResponseEntity.ok().body(provider);
    }

    @GetMapping("/")
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasAnyRole('ADMIN','TECH_AGENT','SALES_AGENT','CLIENT')")
    public ResponseEntity<List<Provider>> getAllProviders() {
        List<Provider> providers = providerService.getAllProviders();
        return ResponseEntity.ok().body(providers);
    }

} 