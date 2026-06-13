package com.example.purchase_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.purchase_service.dto.ProductDTO;
import com.example.purchase_service.feign.InventoryClient;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    private InventoryClient inventoryClient;

    @GetMapping("/{id}")
    public ProductDTO getProduct(@PathVariable Long id) {

        return inventoryClient.getProductById(id);
    }
}