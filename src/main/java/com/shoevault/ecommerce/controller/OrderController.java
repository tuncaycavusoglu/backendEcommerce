package com.shoevault.ecommerce.controller;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/history")
    public ResponseEntity<List<OrderDTO>> getOrderHistory(Authentication authentication) {
        String firebaseUid = authentication.getName();
        return ResponseEntity.ok(orderService.getOrderHistory(firebaseUid));
    }

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(
            @Valid @RequestBody OrderCreateDTO dto,
            Authentication authentication) {
        String firebaseUid = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrder(firebaseUid, dto));
    }
}
