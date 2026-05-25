package com.ex.bai5.controller;

import com.ex.bai5.model.dto.CheckoutRequest;
import com.ex.bai5.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(
            @Valid @RequestBody CheckoutRequest request
    ) {

        orderService.checkout(request);

        return "Checkout thành công";
    }
}
