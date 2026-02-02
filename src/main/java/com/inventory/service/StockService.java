package com.inventory.service;

public interface StockService {

    void updateStock(String productId, int quantity, String type);

}
