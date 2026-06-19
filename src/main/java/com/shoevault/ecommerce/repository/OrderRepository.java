package com.shoevault.ecommerce.repository;

import com.shoevault.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserFirebaseUidOrderByCreatedAtDesc(String userFirebaseUid);
}
