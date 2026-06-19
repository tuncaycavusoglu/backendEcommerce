package com.shoevault.ecommerce.repository;

import com.shoevault.ecommerce.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByProductIdOrderByCreatedAtDesc(Long productId);

    List<Question> findByAnswersIsEmptyOrderByCreatedAtDesc();
}
