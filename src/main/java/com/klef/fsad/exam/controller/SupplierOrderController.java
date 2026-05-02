package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/supplierorder")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService service;

    @PostMapping("/add")
    public String addSupplierOrder(@RequestBody SupplierOrder order) {
        return service.addSupplierOrder(order);
    }

    @GetMapping("/viewall")
    public List<SupplierOrder> getAllSupplierOrders() {
        return service.getAllSupplierOrders();
    }
}
