package com.example.jsonview.repository;

import com.example.jsonview.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Anatoliy Shikin
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
