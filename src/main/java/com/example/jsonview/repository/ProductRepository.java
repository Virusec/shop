package com.example.jsonview.repository;

import com.example.jsonview.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Anatoliy Shikin
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
