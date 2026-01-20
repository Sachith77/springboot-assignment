package com.example.shopkart.handler;

import com.example.shopkart.entity.Transaction;
import com.example.shopkart.logic.TransactionProcessor;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionHandler {
    private final TransactionProcessor transactionProcessor;

    @PostMapping("/initiate")
    public Map<String, Object> initiateTransaction(@RequestBody Map<String, Object> request) throws Exception {
        String purchaseId = (String) request.get("purchaseId");
        Double amount = Double.parseDouble(request.get("amount").toString());
        
        Transaction transaction = transactionProcessor.initiateTransaction(purchaseId, amount);

        Map<String, Object> response = new HashMap<>();
        response.put("transactionId", transaction.getId());
        response.put("purchaseId", transaction.getPurchaseId());
        response.put("gatewayOrderRef", transaction.getGatewayOrderRef());
        response.put("totalAmount", transaction.getTotalAmount());
        response.put("transactionStatus", transaction.getTransactionStatus());
        return response;
    }
}
