package com.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.inventory.service.StockService;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @Autowired
    private StockService stockService;

    @PostMapping("/update")
    public String updateStock(@RequestParam String productId,
                              @RequestParam int quantity,
                              @RequestParam String type) {
        stockService.updateStock(productId, quantity, type);
        return "Stock updated successfully";
    }
}
