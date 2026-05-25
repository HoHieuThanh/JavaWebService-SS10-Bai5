package com.ex.bai5.service;

import com.ex.bai5.model.dto.CheckoutRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final PaymentService paymentService;

    public void checkout(CheckoutRequest request) {

        log.info("Khởi tạo đơn hàng {}", request.getOrderCode());

        paymentService.processPayment(request);
    }
}
