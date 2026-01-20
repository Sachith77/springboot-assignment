package com.example.shopkart.logic;

import com.example.shopkart.entity.Purchase;
import com.example.shopkart.entity.Transaction;
import com.example.shopkart.dao.PurchaseDao;
import com.example.shopkart.dao.TransactionDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionProcessor {
    @Value("${razorpay.key_id:key}")
    private String apiKeyId;

    @Value("${razorpay.key_secret:secret}")
    private String apiKeySecret;

    private final TransactionDao transactionDao;
    private final PurchaseDao purchaseDao;

    public Transaction initiateTransaction(String purchaseId, Double amount) throws Exception {
        Purchase purchase = purchaseDao.findById(purchaseId)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));

        // Simulating gateway order reference for demonstration
        String gatewayOrderRef = "txn_" + java.util.UUID.randomUUID().toString().substring(0, 10);

        Transaction transaction = new Transaction();
        transaction.setPurchaseId(purchaseId);
        transaction.setTotalAmount(amount);
        transaction.setTransactionStatus("AWAITING");
        transaction.setGatewayOrderRef(gatewayOrderRef);
        transaction.setProcessedAt(Instant.now());
        
        return transactionDao.save(transaction);
    }

    public void updateTransactionState(String gatewayOrderRef, String status) {
        Optional<Transaction> transactionOpt = transactionDao.findByGatewayOrderRef(gatewayOrderRef);
        if (transactionOpt.isPresent()) {
            Transaction transaction = transactionOpt.get();
            transaction.setTransactionStatus(status);
            transactionDao.save(transaction);

            if ("COMPLETED".equals(status)) {
                 Purchase purchase = purchaseDao.findById(transaction.getPurchaseId()).orElse(null);
                 if (purchase != null) {
                     purchase.setCurrentStatus("CONFIRMED");
                     purchaseDao.save(purchase);
                 }
            }
        }
    }
}
