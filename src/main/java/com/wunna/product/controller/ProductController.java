package com.wunna.product.controller;


import com.wunna.product.dto.ProductRequest;
import com.wunna.product.dto.ProductResponse;
import com.wunna.product.service.ProductService;
import com.wunna.product.service.ProductServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")


@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductService productService){
        this.productService=productService;
    }


    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("POST /api/products - Request: {}", request);
        ProductResponse response = productService.createProduct(request);
        log.info("POST /api/products - Response: {}", response);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {
        log.info("PUT /api/products/{} - Request: {}", id, request);
        ProductResponse response = productService.updateProduct(id, request);
        log.info("PUT /api/products/{} - Response: {}", id, response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        log.info("GET /api/products/{} - Request received", id);
        ProductResponse response = productService.getProductById(id);
        log.info("GET /api/products/{} - Response: {}", id, response);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        log.info("GET /api/products - Request received");
        List<ProductResponse> response = productService.getAllProducts();
        log.info("GET /api/products - Response: {} products returned", response.size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<ProductResponse>> getAllProductsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("GET /api/products/paginated - Request: page={}, size={}", page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductResponse> response = productService.getAllProductsPaginated(pageable);
        log.info("GET /api/products/paginated - Response: Total elements={}, Total pages={}",
                response.getTotalElements(), response.getTotalPages());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/quantity")
    public ResponseEntity<ProductResponse> updateQuantity(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        log.info("PATCH /api/products/{}/quantity - Request: {}", id, request);

        Integer quantityChange = request.get("quantityChange");
        if (quantityChange == null) {
            throw new IllegalArgumentException("quantityChange is required");
        }

        ProductResponse response = productService.updateQuantity(id, quantityChange);
        log.info("PATCH /api/products/{}/quantity - Response: {}", id, response);
        return ResponseEntity.ok(response);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
//        log.info("DELETE /api/products/{} - Request received", id);
//        productService.deleteProduct(id);
//        log.info("DELETE /api/products/{} - Product deleted successfully", id);
//        return ResponseEntity.noContent().build();
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteProduct(@PathVariable Long id) {
        log.info("DELETE /api/products/{} - Request received", id);
        productService.deleteProduct(id);
        log.info("DELETE /api/products/{} - Product deleted successfully", id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Product deleted successfully");
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/zero-quantity")
    public ResponseEntity<Map<String, String>> deleteProductsWithZeroQuantity() {
        log.info("DELETE /api/products/zero-quantity - Request received");
        productService.deleteProductsWithZeroQuantity();
        log.info("DELETE /api/products/zero-quantity - Zero quantity products deleted");
        return ResponseEntity.ok(Map.of("message", "Products with zero quantity deleted successfully"));
    }
}
