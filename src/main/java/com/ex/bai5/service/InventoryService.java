package com.ex.bai5.service;

import com.ex.bai5.model.dto.CheckoutRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {

    public void updateInventory(CheckoutRequest request) {

        log.info("Bắt đầu trừ kho cho đơn {}", request.getOrderCode());

        throw new RuntimeException("Inventory Update Failed");
    }
}
