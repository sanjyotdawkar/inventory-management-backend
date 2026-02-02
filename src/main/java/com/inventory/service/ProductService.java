package com.inventory.service;

import com.inventory.model.Product;
import java.util.List;

public interface ProductService {

    Product saveProduct(Product product);
    
    

    List<Product> getAllProducts();

    Product getProductByProductId(String productId);

    Product addStock(String productId, int quantity);

    Product removeStock(String productId, int quantity);

    List<Product> getLowStockProducts();
    
    
}
