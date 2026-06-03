package com.rikkeistore.promo.controller;

import com.rikkeistore.promo.dto.ApplyPromotionRequest;
import com.rikkeistore.promo.dto.ApplyPromotionResponse;
import com.rikkeistore.promo.dto.PromotionCreateRequest;
import com.rikkeistore.promo.entity.Promotion;
import com.rikkeistore.promo.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody PromotionCreateRequest request) {
        log.debug("Nhận request tạo promotion: code={}, discountPercent={}, isActive={}",
                request.getCode(), request.getDiscountPercent(), request.getIsActive());
        Promotion promotion = promotionService.createPromotion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(promotion);
    }

    @PostMapping("/apply")
    public ResponseEntity<ApplyPromotionResponse> applyPromotion(@Valid @RequestBody ApplyPromotionRequest request) {
        log.debug("Nhận request áp dụng promotion: orderId={}, promoCode={}",
                request.getOrderId(), request.getPromoCode());
        ApplyPromotionResponse response = promotionService.applyPromotion(request);
        return ResponseEntity.ok(response);
    }
}
