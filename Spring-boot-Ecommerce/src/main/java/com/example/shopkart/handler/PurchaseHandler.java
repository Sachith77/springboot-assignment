package com.example.shopkart.handler;

import com.example.shopkart.entity.Purchase;
import com.example.shopkart.entity.PurchaseLineItem;
import com.example.shopkart.entity.Transaction;
import com.example.shopkart.logic.PurchaseManager;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseHandler {
    private final PurchaseManager purchaseManager;

    @PostMapping
    public Map<String, Object> initiatePurchase(@RequestBody Map<String, String> request) {
        String customerId = request.get("customerId");
        Purchase purchase = purchaseManager.initiatePurchase(customerId);
        List<PurchaseLineItem> items = purchaseManager.fetchPurchaseLineItems(purchase.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("id", purchase.getId());
        response.put("customerId", purchase.getCustomerId());
        response.put("grandTotal", purchase.getGrandTotal());
        response.put("currentStatus", purchase.getCurrentStatus());
        response.put("lineItems", items);
        return response;
    }

    @GetMapping("/{purchaseId}")
    public Map<String, Object> fetchPurchase(@PathVariable String purchaseId) {
        Purchase purchase = purchaseManager.fetchPurchase(purchaseId);
        List<PurchaseLineItem> items = purchaseManager.fetchPurchaseLineItems(purchaseId);
        Transaction transaction = purchaseManager.fetchPurchaseTransaction(purchaseId).orElse(null);

        Map<String, Object> response = new HashMap<>();
        response.put("id", purchase.getId());
        response.put("customerId", purchase.getCustomerId());
        response.put("grandTotal", purchase.getGrandTotal());
        response.put("currentStatus", purchase.getCurrentStatus());
        if (transaction != null) {
            Map<String, Object> transactionInfo = new HashMap<>();
            transactionInfo.put("id", transaction.getId());
            transactionInfo.put("transactionStatus", transaction.getTransactionStatus());
            transactionInfo.put("totalAmount", transaction.getTotalAmount());
            response.put("transaction", transactionInfo);
        }
        response.put("lineItems", items);
        return response;
    }
}
