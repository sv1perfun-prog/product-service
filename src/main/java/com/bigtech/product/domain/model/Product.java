package com.bigtech.product.domain.model;

import java.math.BigDecimal;

public record Product(Long id, String name, BigDecimal price, String image, String description) {
}
