package com.example.shopkart.handler;

import com.example.shopkart.logic.TransactionProcessor;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.Map;

@RestController
@RequestMapping("/api/callbacks")
@RequiredArgsConstructor
public class TransactionCallbackHandler {
    private final TransactionProcessor transactionProcessor;

    @PostMapping("/transaction")
    public void handleTransactionCallback(@RequestBody Map<String, Object> payload) {
        // Logic to extract gateway_order_ref and status from payload
        // Simplified extraction based on typical payment gateway patterns
        
        try {
           Map<String, Object> payloadMap = (Map<String, Object>) payload.get("payload");
           Map<String, Object> transactionMap = (Map<String, Object>) payloadMap.get("payment");
           Map<String, Object> entityMap = (Map<String, Object>) transactionMap.get("entity");
           
           String gatewayOrderRef = (String) entityMap.get("order_id");
           String status = (String) entityMap.get("status");
           
           if ("captured".equals(status)) {
               transactionProcessor.updateTransactionState(gatewayOrderRef, "COMPLETED");
           }
        } catch (Exception e) {
            // Ignore parse errors for demonstration
        }
    }
}
