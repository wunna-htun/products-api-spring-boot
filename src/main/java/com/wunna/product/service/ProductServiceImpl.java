package com.wunna.product.service;



import com.wunna.product.dto.ProductRequest;
import com.wunna.product.dto.ProductResponse;
import com.wunna.product.exception.ResourceNotFoundException;
import com.wunna.product.model.Product;
import com.wunna.product.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service


public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);


    public ProductServiceImpl(ProductRepository productRepository){
        this.productRepository=productRepository;

    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Creating new product: {}", request.getName());

        Product product = new Product();
        product.setName(request.getName());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());

        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with ID: {}", savedProduct.getId());

        return mapToResponse(savedProduct);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        log.info("Updating product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        product.setName(request.getName());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());

        Product updatedProduct = productRepository.save(product);
        log.info("Product updated successfully with ID: {}", updatedProduct.getId());

        return mapToResponse(updatedProduct);
    }

    @Override
    public ProductResponse getProductById(Long id) {
        log.info("Fetching product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        return mapToResponse(product);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all products");

        List<Product> products = productRepository.findAllByOrderByUpdatedAtDesc();
        return products.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<ProductResponse> getAllProductsPaginated(Pageable pageable) {
        log.info("Fetching all products with pagination - Page: {}, Size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<Product> products = productRepository.findAllByOrderByUpdatedAtDesc(pageable);
        return products.map(this::mapToResponse);
    }


    @Override
    @Transactional
    public ProductResponse updateQuantity(Long id, Integer quantity) {
        log.info("Setting quantity for product ID: {} to {}", id, quantity);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));

        if (quantity < 0) {
            log.warn("Attempted to set negative quantity. Setting to 0 instead.");
            quantity = 0;
        }

        product.setQuantity(quantity);

        // Optional: mark or log if quantity is zero
        if (quantity == 0) {
            log.info("Product ID {} quantity is now zero", id);
            // Optional: you could delete the product automatically
             productRepository.deleteById(id);
            return mapToResponse(product);
        }

        Product updatedProduct = productRepository.save(product);
        log.info("Product quantity set. New quantity: {}", quantity);

        return mapToResponse(updatedProduct);
    }



    @Override
    @Transactional
    public void deleteProduct(Long id) {
        log.info("Deleting product with ID: {}", id);

        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with ID: " + id);
        }

        productRepository.deleteById(id);
        log.info("Product deleted successfully with ID: {}", id);
    }

    @Override
    @Transactional
    public void deleteProductsWithZeroQuantity() {
        log.info("Deleting all products with zero quantity");

        List<Product> zeroQuantityProducts = productRepository.findByQuantity(0);

        if (!zeroQuantityProducts.isEmpty()) {
            productRepository.deleteAll(zeroQuantityProducts);
            log.info("Deleted {} products with zero quantity", zeroQuantityProducts.size());
        } else {
            log.info("No products with zero quantity found");
        }
    }

    private ProductResponse mapToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getQuantity(),
                product.getPrice(),
                product.getDescription(),
                product.getCategory(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
