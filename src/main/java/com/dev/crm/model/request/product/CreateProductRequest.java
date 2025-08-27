package com.dev.crm.model.request.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductRequest {

    @NotNull(message = "providerId must not be null")
    private Long providerId;

    @NotBlank(message = "name must not be blank")
    private String name;

    private String description;

    @NotNull(message = "price must not be blank")
    private BigDecimal price;

} 