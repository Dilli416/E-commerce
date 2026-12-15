package com.example.ecommerce.order.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateRequest(@NotNull @Positive Long userId, @NotNull @Positive Long productId, @NotNull @Positive Integer quantity) {}
