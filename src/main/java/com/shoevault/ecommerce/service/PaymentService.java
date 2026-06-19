package com.shoevault.ecommerce.service;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.*;
import com.shoevault.ecommerce.exception.*;
import com.shoevault.ecommerce.repository.*;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional(readOnly = true)
public class PaymentService {

    private final ProductRepository productRepository;
    private final VariantRepository variantRepository;

    public PaymentService(ProductRepository productRepository,
                          VariantRepository variantRepository) {
        this.productRepository = productRepository;
        this.variantRepository = variantRepository;
    }

    public PaymentIntentDTO createPaymentIntent(PaymentCreateDTO dto) {
        // Toplam tutarı hesapla
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (PaymentCreateDTO.PaymentItemDTO item : dto.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ürün", item.getProductId()));

            Variant variant = variantRepository.findById(item.getVariantId())
                    .orElseThrow(() -> new ResourceNotFoundException("Varyant", item.getVariantId()));

            // Stok kontrolü
            if (variant.getStockQuantity() < item.getQuantity()) {
                throw new InsufficientStockException(
                        product.getName() + " - " + variant.getSize() + " numara için yeterli stok yok.");
            }

            totalAmount = totalAmount.add(
                    product.getBasePrice().multiply(BigDecimal.valueOf(item.getQuantity()))
            );
        }

        // Stripe PaymentIntent oluştur (TRY kuruş cinsinden)
        long amountInKurus = totalAmount.multiply(BigDecimal.valueOf(100)).longValue();

        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amountInKurus)
                    .setCurrency("try")
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                    .setEnabled(true)
                                    .build()
                    )
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            return PaymentIntentDTO.builder()
                    .clientSecret(intent.getClientSecret())
                    .amount(totalAmount)
                    .currency("TRY")
                    .build();

        } catch (StripeException e) {
            throw new PaymentException("Ödeme oluşturulurken hata: " + e.getMessage(), e);
        }
    }
}
