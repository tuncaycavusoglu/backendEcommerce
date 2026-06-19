package com.shoevault.ecommerce.service;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.*;
import com.shoevault.ecommerce.exception.*;
import com.shoevault.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final VariantRepository variantRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        VariantRepository variantRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
    }

    public List<OrderDTO> getOrderHistory(String firebaseUid) {
        return orderRepository.findByUserFirebaseUidOrderByCreatedAtDesc(firebaseUid).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderDTO createOrder(String firebaseUid, OrderCreateDTO dto) {
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (OrderCreateDTO.OrderItemCreateDTO itemDTO : dto.getItems()) {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ürün", itemDTO.getProductId()));

            Variant variant = variantRepository.findById(itemDTO.getVariantId())
                    .orElseThrow(() -> new ResourceNotFoundException("Varyant", itemDTO.getVariantId()));

            // Stok kontrolü
            if (variant.getStockQuantity() < itemDTO.getQuantity()) {
                throw new InsufficientStockException(
                        product.getName() + " - " + variant.getSize() + " numara için yeterli stok yok. " +
                        "Mevcut: " + variant.getStockQuantity() + ", İstenen: " + itemDTO.getQuantity());
            }

            // Stok düş
            variant.setStockQuantity(variant.getStockQuantity() - itemDTO.getQuantity());
            variantRepository.save(variant);

            BigDecimal itemTotal = product.getBasePrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity()));
            totalPrice = totalPrice.add(itemTotal);

            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .variant(variant)
                    .quantity(itemDTO.getQuantity())
                    .unitPrice(product.getBasePrice())
                    .productName(product.getName())
                    .productBrand(product.getBrand())
                    .productImageUrl(product.getImageUrl())
                    .selectedSize(variant.getSize())
                    .build();

            orderItems.add(orderItem);
        }

        Order order = Order.builder()
                .userFirebaseUid(firebaseUid)
                .totalPrice(totalPrice)
                .status("PAID")
                .stripePaymentId(dto.getStripePaymentId())
                .items(new ArrayList<>())
                .build();

        // İlişkileri kur
        for (OrderItem item : orderItems) {
            item.setOrder(order);
            order.getItems().add(item);
        }

        Order saved = orderRepository.save(order);
        return toDTO(saved);
    }

    private OrderDTO toDTO(Order order) {
        return OrderDTO.builder()
                .id(order.getId())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .stripePaymentId(order.getStripePaymentId())
                .items(order.getItems().stream()
                        .map(item -> OrderItemDTO.builder()
                                .id(item.getId())
                                .productId(item.getProduct().getId())
                                .variantId(item.getVariant().getId())
                                .productName(item.getProductName())
                                .productBrand(item.getProductBrand())
                                .productImageUrl(item.getProductImageUrl())
                                .selectedSize(item.getSelectedSize())
                                .quantity(item.getQuantity())
                                .unitPrice(item.getUnitPrice())
                                .build())
                        .collect(Collectors.toList()))
                .createdAt(order.getCreatedAt())
                .build();
    }
}
