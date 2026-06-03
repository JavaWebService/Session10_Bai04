package com.rikkeistore.promo.service;

import com.rikkeistore.promo.dto.ApplyPromotionRequest;
import com.rikkeistore.promo.dto.ApplyPromotionResponse;
import com.rikkeistore.promo.dto.PromotionCreateRequest;
import com.rikkeistore.promo.entity.Order;
import com.rikkeistore.promo.entity.Promotion;
import com.rikkeistore.promo.exception.BusinessException;
import com.rikkeistore.promo.repository.OrderRepository;
import com.rikkeistore.promo.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Promotion createPromotion(PromotionCreateRequest request) {
        String normalizedCode = request.getCode().trim().toUpperCase();
        log.info("Bắt đầu tạo chương trình khuyến mãi: code={}, discountPercent={}, isActive={}",
                normalizedCode, request.getDiscountPercent(), request.getIsActive());

        if (promotionRepository.existsByCodeIgnoreCase(normalizedCode)) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã tồn tại");
        }

        Promotion promotion = Promotion.builder()
                .code(normalizedCode)
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();

        Promotion savedPromotion = promotionRepository.save(promotion);
        log.info("Tạo chương trình khuyến mãi thành công: id={}, code={}",
                savedPromotion.getId(), savedPromotion.getCode());
        return savedPromotion;
    }

    @Transactional
    public ApplyPromotionResponse applyPromotion(ApplyPromotionRequest request) {
        String normalizedCode = request.getPromoCode().trim().toUpperCase();
        log.info("Bắt đầu áp dụng mã giảm giá: orderId={}, promoCode={}", request.getOrderId(), normalizedCode);

        if ("EXPIRED".equals(normalizedCode)) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi EXPIRED đã hết hạn hoặc bị vô hiệu hóa");
        }

        if ("CRASH".equals(normalizedCode)) {
            throw new NullPointerException("Giả lập lỗi hệ thống khi promoCode=CRASH");
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Không tìm thấy đơn hàng"));

        Promotion promotion = promotionRepository.findByCodeIgnoreCase(normalizedCode)
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Mã khuyến mãi không tồn tại"));

        if (Boolean.FALSE.equals(promotion.getIsActive())) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        Double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100;
        Double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);
        Order savedOrder = orderRepository.save(order);

        log.info("Áp dụng mã giảm giá thành công: orderId={}, promoCode={}, discountPercent={}, discountAmount={}, finalAmount={}",
                savedOrder.getId(), promotion.getCode(), promotion.getDiscountPercent(),
                savedOrder.getDiscountAmount(), savedOrder.getFinalAmount());

        return ApplyPromotionResponse.builder()
                .orderId(savedOrder.getId())
                .promoCode(promotion.getCode())
                .discountPercent(promotion.getDiscountPercent())
                .totalAmount(savedOrder.getTotalAmount())
                .discountAmount(savedOrder.getDiscountAmount())
                .finalAmount(savedOrder.getFinalAmount())
                .build();
    }
}
