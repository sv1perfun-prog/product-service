package com.bigtech.product.interfaces.rest;

import com.bigtech.product.application.ProductService;
import com.bigtech.product.interfaces.rest.dto.CreateProductRequest;
import com.bigtech.product.interfaces.rest.dto.ProductResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> list() {
        return productService.listProducts().stream().map(ProductResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable Long id) {
        return ProductResponse.from(productService.getProduct(id));
    }

    /** Requires a valid Bearer token. Admin roles are planned for a later stage. */
    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        var product = productService.createProduct(
                request.name(), request.price(), request.image(), request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductResponse.from(product));
    }
}
