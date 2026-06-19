package com.shoevault.ecommerce.controller;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products/{productId}/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<List<QuestionDTO>> getQuestions(@PathVariable Long productId) {
        return ResponseEntity.ok(questionService.getQuestionsByProductId(productId));
    }

    @PostMapping
    public ResponseEntity<QuestionDTO> createQuestion(
            @PathVariable Long productId,
            @Valid @RequestBody QuestionCreateDTO dto,
            Authentication authentication) {
        String firebaseUid = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createQuestion(productId, firebaseUid, dto));
    }
}
