package com.code.Product_Inventory_Management.services;

import com.code.Product_Inventory_Management.entitie.Product;
import com.code.Product_Inventory_Management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Product Not Found: " + id)
        );
    }

    @Override
    public Product updateProduct(Long id, Product product) {

        Product existing = productRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Product Not Found: " + id)
        );

        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setBrand(product.getBrand());

        return productRepository.save(existing);
    }

    @Override
    public void deleteProduct(Long id) {

        Product existing = productRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Product Not Found: " + id)
        );

        productRepository.delete(existing);
    }
}