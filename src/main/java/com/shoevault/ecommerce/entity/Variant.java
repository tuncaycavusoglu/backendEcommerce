package com.shoevault.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "variants")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Variant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer size;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;
}
