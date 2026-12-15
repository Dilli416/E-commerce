package com.example.ecommerce.user.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateRequest(@NotBlank String name, @NotBlank @Email String email) {}
