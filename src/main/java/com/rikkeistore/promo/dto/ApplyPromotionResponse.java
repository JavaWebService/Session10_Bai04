package com.rikkeistore.promo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplyPromotionResponse {

    private Long orderId;
    private String promoCode;
    private Integer discountPercent;
    private Double totalAmount;
    private Double discountAmount;
    private Double finalAmount;
}
