package com.shoevault.ecommerce.controller;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.service.AdminService;
import com.shoevault.ecommerce.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    private final QuestionService questionService;

    public AdminController(AdminService adminService, QuestionService questionService) {
        this.adminService = adminService;
        this.questionService = questionService;
    }

    // ─── Ürün Ekleme ──────────────────────────────
    @PostMapping("/products")
    public ResponseEntity<ProductDTO> createProduct(
            @Valid @RequestBody AdminProductCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(adminService.createProduct(dto));
    }

    // ─── Ürün Listesi (Admin) ─────────────────────
    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(adminService.getAllProductsForAdmin());
    }

    // ─── Stok Güncelleme ──────────────────────────
    @PutMapping("/products/stock")
    public ResponseEntity<VariantDTO> updateStock(
            @Valid @RequestBody AdminStockUpdateDTO dto) {
        return ResponseEntity.ok(adminService.updateStock(dto));
    }

    // ─── Cevaplanmamış Sorular ────────────────────
    @GetMapping("/questions/unanswered")
    public ResponseEntity<List<QuestionDTO>> getUnansweredQuestions() {
        return ResponseEntity.ok(questionService.getUnansweredQuestions());
    }

    // ─── Soruya Cevap Yazma ───────────────────────
    @PostMapping("/questions/{questionId}/answers")
    public ResponseEntity<AnswerDTO> answerQuestion(
            @PathVariable Long questionId,
            @Valid @RequestBody AnswerCreateDTO dto,
            Authentication authentication) {
        String adminUid = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createAnswer(questionId, adminUid, dto));
    }
}
