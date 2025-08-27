package com.dev.crm.model.request.subscription;

import com.dev.crm.domain.subscription.PaymentMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillingDTO {

    @NotNull(message = "address must not be null")
    private BigDecimal amount;

    @NotNull(message = "paymentMethod must not be null")
    private PaymentMethod paymentMethod;

    @NotBlank(message = "currency must not be blank")
    private String currency;

    private String transactionId;

} 