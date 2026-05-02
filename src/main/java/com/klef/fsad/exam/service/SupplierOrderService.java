package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository repository;

    public String addSupplierOrder(SupplierOrder order) {
        if (order.getSupplierOrderId() == null) {
            return "Supplier Order ID must not be null";
        }
        repository.save(order);
        return "Supplier Order added successfully";
    }

    public List<SupplierOrder> getAllSupplierOrders() {
        return repository.findAll();
    }
}
