package com.ex.bai5.service;

import com.ex.bai5.model.dto.CheckoutRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final InventoryService inventoryService;

    public void processPayment(CheckoutRequest request) {

        log.info("Thanh toán đơn hàng {}", request.getOrderCode());

        inventoryService.updateInventory(request);
    }
}
