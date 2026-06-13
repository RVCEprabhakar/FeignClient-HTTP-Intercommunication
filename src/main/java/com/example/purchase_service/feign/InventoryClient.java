package com.example.purchase_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.purchase_service.dto.ProductDTO;

@FeignClient(name="inventory-client", url="http://localhost:8085")
public interface InventoryClient {

    @GetMapping("/inventory/{id}")
    ProductDTO getProductById(@PathVariable Long id);

}