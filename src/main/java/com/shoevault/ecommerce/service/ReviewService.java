package com.shoevault.ecommerce.service;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.*;
import com.shoevault.ecommerce.exception.ResourceNotFoundException;
import com.shoevault.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         ProductRepository productRepository,
                         UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public List<ReviewDTO> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ReviewDTO createReview(Long productId, String firebaseUid, ReviewCreateDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün", productId));

        // Aynı kullanıcı aynı ürüne sadece bir yorum yapabilir
        if (reviewRepository.existsByProductIdAndUserFirebaseUid(productId, firebaseUid)) {
            throw new IllegalArgumentException("Bu ürüne zaten yorum yaptınız.");
        }

        String displayName = userRepository.findByFirebaseUid(firebaseUid)
                .map(AppUser::getDisplayName)
                .orElse("Anonim");

        Review review = Review.builder()
                .product(product)
                .userFirebaseUid(firebaseUid)
                .userDisplayName(displayName)
                .rating(dto.getRating())
                .comment(dto.getComment())
                .build();

        Review saved = reviewRepository.save(review);
        return toDTO(saved);
    }

    private ReviewDTO toDTO(Review review) {
        return ReviewDTO.builder()
                .id(review.getId())
                .productId(review.getProduct().getId())
                .userDisplayName(review.getUserDisplayName())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
