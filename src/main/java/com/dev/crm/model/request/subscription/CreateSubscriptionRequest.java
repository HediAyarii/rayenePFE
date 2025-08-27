package com.dev.crm.model.request.subscription;

import com.dev.crm.domain.subscription.SubscriptionPeriod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateSubscriptionRequest {

    private Long userId;

    @NotNull(message = "period must not be null")
    private SubscriptionPeriod period;

    @NotNull(message = "providerId must not be null")
    private Long providerId;

    @NotEmpty(message = "productIds must not be empty")
    private List<Long> productIds;

    @Valid
    @NotNull(message = "billing must not be null")
    private BillingDTO billing;

} 