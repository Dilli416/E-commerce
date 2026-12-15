package com.example.ecommerce.payment.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateRequest(@NotNull @Positive Long orderId, @NotNull @Positive @Digits(integer=17, fraction=2) BigDecimal amount) {}
