package com.rikkeistore.promo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderCreateRequest {

    @NotNull(message = "Tổng tiền đơn hàng không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Tổng tiền đơn hàng phải lớn hơn 0")
    private Double totalAmount;
}
