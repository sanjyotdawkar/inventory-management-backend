package com.inventory.service.impl;

import com.inventory.model.Product;
import com.inventory.model.StockTransaction;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockTransactionRepository;
import com.inventory.service.StockService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class StockServiceImpl implements StockService {

    private final ProductRepository productRepository;
    private final StockTransactionRepository stockRepo;

    public StockServiceImpl(ProductRepository productRepository,
                            StockTransactionRepository stockRepo) {
        this.productRepository = productRepository;
        this.stockRepo = stockRepo;
    }

    @Override
    public void updateStock(String productId, int quantity, String type) {

        Product product = productRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (type.equalsIgnoreCase("IN")) {
            product.setQuantity(product.getQuantity() + quantity);
        } else {
            product.setQuantity(product.getQuantity() - quantity);
        }

        productRepository.save(product);

        StockTransaction tx = new StockTransaction();
        tx.setProductId(productId);
        tx.setChangeQuantity(quantity);
        tx.setTransactionType(type);
        tx.setTransactionDate(LocalDateTime.now());

        stockRepo.save(tx);
    }
}
