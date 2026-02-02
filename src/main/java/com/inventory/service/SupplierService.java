package com.inventory.service;

import java.util.List;
import com.inventory.model.Supplier;

public interface SupplierService {
    Supplier addSupplier(Supplier supplier);
    List<Supplier> getAllSuppliers();
}
