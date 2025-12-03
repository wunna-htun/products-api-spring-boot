package com.wunna.product.repository;

import com.wunna.product.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findAll(Pageable pageable);

    List<Product> findAllByOrderByUpdatedAtDesc();

    Page<Product> findAllByOrderByUpdatedAtDesc(Pageable pageable);
    List<Product> findByQuantity(Integer quantity);
    List<Product> findByQuantityGreaterThan(Integer quantity);
}
