package com.example.shopkart.handler;

import com.example.shopkart.entity.ShoppingBasketEntry;
import com.example.shopkart.logic.ShoppingBasketManager;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/basket")
@RequiredArgsConstructor
public class ShoppingBasketHandler {
    private final ShoppingBasketManager shoppingBasketManager;

    @PostMapping("/add")
    public ShoppingBasketEntry addItemToBasket(@RequestBody Map<String, Object> request) {
        String customerId = (String) request.get("customerId");
        String merchandiseId = (String) request.get("merchandiseId");
        Integer qty = (Integer) request.get("qty");
        return shoppingBasketManager.addItemToBasket(customerId, merchandiseId, qty);
    }

    @GetMapping("/{customerId}")
    public List<ShoppingBasketEntry> retrieveBasket(@PathVariable String customerId) {
        return shoppingBasketManager.retrieveBasket(customerId);
    }

    @DeleteMapping("/{customerId}/empty")
    public Map<String, String> emptyBasket(@PathVariable String customerId) {
        shoppingBasketManager.emptyBasket(customerId);
        return Map.of("message", "Shopping basket emptied successfully");
    }
}
