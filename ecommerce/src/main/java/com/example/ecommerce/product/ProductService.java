package com.example.ecommerce.product;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product updated) {
        Product existing = getById(id);
        existing.setName(updated.getName());
        existing.setSlug(updated.getSlug());
        existing.setDescription(updated.getDescription());
        existing.setBasePrice(updated.getBasePrice());
        existing.setSalePrice(updated.getSalePrice());
        existing.setBrand(updated.getBrand());
        existing.setStatus(updated.getStatus());
        existing.setIsFeatured(updated.getIsFeatured());
        return productRepository.save(existing);
    }

    public void delete(Long id) {
        Product existing = getById(id);
        existing.setStatus("archived");
        productRepository.save(existing);
    }
}
