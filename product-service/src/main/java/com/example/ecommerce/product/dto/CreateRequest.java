package com.example.ecommerce.product.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateRequest(@NotBlank String name, @NotNull @PositiveOrZero @Digits(integer=17, fraction=2) BigDecimal price, @NotNull @PositiveOrZero Integer stock) {}
