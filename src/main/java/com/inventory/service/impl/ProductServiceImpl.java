package com.inventory.service.impl;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import com.inventory.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductByProductId(String productId) {
        return productRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Product addStock(String productId, int quantity) {
        Product product = getProductByProductId(productId);
        product.setQuantity(product.getQuantity() + quantity);
        return productRepository.save(product);
    }

  /*  @Override
    public Product removeStock(String productId, int quantity) {
        Product product = getProductByProductId(productId);
        product.setQuantity(product.getQuantity() - quantity);
        return productRepository.save(product);
    }
    */
    
    @Override
    public Product removeStock(String productId, int quantity) {

        Product product = getProductByProductId(productId);

        // ✅ STOCK VALIDATION
        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Not enough stock available");
        }

        // ✅ SAFE REDUCTION
        product.setQuantity(product.getQuantity() - quantity);

        return productRepository.save(product);
    }


    @Override
    public List<Product> getLowStockProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getQuantity() <= p.getMinQuantity())
                .toList();
    }
}
