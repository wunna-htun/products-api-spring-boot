package com.wunna.product.service;

import com.wunna.product.dto.ProductRequest;
import com.wunna.product.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(Long id, ProductRequest request);
    ProductResponse getProductById(Long id);
    List<ProductResponse> getAllProducts();
    Page<ProductResponse> getAllProductsPaginated(Pageable pageable);
    ProductResponse updateQuantity(Long id, Integer quantityChange);
    void deleteProduct(Long id);
    void deleteProductsWithZeroQuantity();
}
