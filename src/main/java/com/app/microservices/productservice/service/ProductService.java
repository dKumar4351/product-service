package com.app.microservices.productservice.service;

import com.app.microservices.productservice.dto.ProductRequest;
import com.app.microservices.productservice.dto.ProductResponse;
import com.app.microservices.productservice.model.Product;
import com.app.microservices.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .skuCode(productRequest.skuCode())
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .build();
        productRepository.save(product);
        log.info("Product {} created sucessfully", product.getName());

        return new ProductResponse(product.getId(), product.getSkuCode(), product.getName(), product.getDescription(), product.getPrice());
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }
}
