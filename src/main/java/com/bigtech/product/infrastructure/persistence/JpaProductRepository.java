package com.bigtech.product.infrastructure.persistence;

import com.bigtech.product.domain.model.Product;
import com.bigtech.product.domain.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

/** Adapter that maps the domain {@link ProductRepository} port onto Spring Data JPA. */
@Repository
class JpaProductRepository implements ProductRepository {

    private final SpringDataProductRepository jpa;

    JpaProductRepository(SpringDataProductRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(JpaProductRepository::toDomain).toList();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(JpaProductRepository::toDomain);
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = new ProductEntity();
        entity.setName(product.name());
        entity.setPrice(product.price());
        entity.setImage(product.image());
        entity.setDescription(product.description());
        return toDomain(jpa.save(entity));
    }

    private static Product toDomain(ProductEntity e) {
        return new Product(e.getId(), e.getName(), e.getPrice(), e.getImage(), e.getDescription());
    }
}
