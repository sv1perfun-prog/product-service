package com.bigtech.product.interfaces.rest.dto;

import com.bigtech.product.domain.model.Product;
import java.math.BigDecimal;

public record ProductResponse(Long id, String name, BigDecimal price, String image, String description) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.id(), product.name(), product.price(), product.image(), product.description());
    }
}
