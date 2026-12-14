package com.bigtech.product.application;

import com.bigtech.product.domain.exception.ProductNotFoundException;
import com.bigtech.product.domain.model.Product;
import com.bigtech.product.domain.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    @Transactional(readOnly = true)
    public List<Product> listProducts() {
        return products.findAll();
    }

    @Transactional(readOnly = true)
    public Product getProduct(Long id) {
        return products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Transactional
    public Product createProduct(String name, BigDecimal price, String image, String description) {
        return products.save(new Product(null, name.trim(), price, image, description));
    }
}
