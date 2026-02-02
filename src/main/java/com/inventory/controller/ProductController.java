package com.inventory.controller;

import com.inventory.model.Product;
import com.inventory.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{productId}")
    public Product getProductById(@PathVariable String productId) {
        return productService.getProductByProductId(productId);
    }

    @PutMapping("/{productId}/add/{qty}")
    public Product addStock(@PathVariable String productId, @PathVariable int qty) {
        return productService.addStock(productId, qty);
    }

   /* @PutMapping("/{productId}/remove/{qty}")
    public Product removeStock(@PathVariable String productId, @PathVariable int qty) {
        return productService.removeStock(productId, qty);
    }
    */
    
    @PutMapping("/{productId}/removeStock")
    public Product removeStock(
            @PathVariable String productId,
            @RequestParam int quantity) {
        return productService.removeStock(productId, quantity);
    }


    @GetMapping("/low-stock")
    public List<Product> lowStockProducts() {
        return productService.getLowStockProducts();
    }
}
