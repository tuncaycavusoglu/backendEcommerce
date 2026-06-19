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
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public QuestionService(QuestionRepository questionRepository,
                           AnswerRepository answerRepository,
                           ProductRepository productRepository,
                           UserRepository userRepository) {
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public List<QuestionDTO> getQuestionsByProductId(Long productId) {
        return questionRepository.findByProductIdOrderByCreatedAtDesc(productId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<QuestionDTO> getUnansweredQuestions() {
        return questionRepository.findByAnswersIsEmptyOrderByCreatedAtDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public QuestionDTO createQuestion(Long productId, String firebaseUid, QuestionCreateDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün", productId));

        String displayName = userRepository.findByFirebaseUid(firebaseUid)
                .map(AppUser::getDisplayName)
                .orElse("Anonim");

        Question question = Question.builder()
                .product(product)
                .userFirebaseUid(firebaseUid)
                .userDisplayName(displayName)
                .questionText(dto.getQuestionText())
                .build();

        Question saved = questionRepository.save(question);
        return toDTO(saved);
    }

    @Transactional
    public AnswerDTO createAnswer(Long questionId, String adminFirebaseUid, AnswerCreateDTO dto) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Soru", questionId));

        String displayName = userRepository.findByFirebaseUid(adminFirebaseUid)
                .map(AppUser::getDisplayName)
                .orElse("Admin");

        Answer answer = Answer.builder()
                .question(question)
                .adminFirebaseUid(adminFirebaseUid)
                .adminDisplayName(displayName)
                .answerText(dto.getAnswerText())
                .build();

        Answer saved = answerRepository.save(answer);

        return AnswerDTO.builder()
                .id(saved.getId())
                .adminDisplayName(saved.getAdminDisplayName())
                .answerText(saved.getAnswerText())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    private QuestionDTO toDTO(Question question) {
        return QuestionDTO.builder()
                .id(question.getId())
                .productId(question.getProduct().getId())
                .productName(question.getProduct().getName())
                .userDisplayName(question.getUserDisplayName())
                .questionText(question.getQuestionText())
                .answers(question.getAnswers().stream()
                        .map(a -> AnswerDTO.builder()
                                .id(a.getId())
                                .adminDisplayName(a.getAdminDisplayName())
                                .answerText(a.getAnswerText())
                                .createdAt(a.getCreatedAt())
                                .build())
                        .collect(Collectors.toList()))
                .createdAt(question.getCreatedAt())
                .build();
    }
}
