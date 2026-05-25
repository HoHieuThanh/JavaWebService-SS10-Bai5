package com.ex.bai5.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CheckoutRequest {

    @NotBlank(message = "orderCode không được để trống")
    private String orderCode;

    @Min(value = 1, message = "amount phải > 0")
    private Double amount;
}
