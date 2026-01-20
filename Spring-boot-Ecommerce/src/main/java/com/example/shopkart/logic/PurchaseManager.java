package com.example.shopkart.logic;

import com.example.shopkart.entity.*;
import com.example.shopkart.dao.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class PurchaseManager {
    private final PurchaseDao purchaseDao;
    private final PurchaseLineItemDao purchaseLineItemDao;
    private final ShoppingBasketDao shoppingBasketDao;
    private final MerchandiseDao merchandiseDao;
    private final TransactionDao transactionDao;

    @Transactional
    public Purchase initiatePurchase(String customerId) {
        List<ShoppingBasketEntry> basketEntries = shoppingBasketDao.findByCustomerId(customerId);
        if (basketEntries.isEmpty()) {
            throw new RuntimeException("Shopping basket is empty");
        }

        double grandTotal = 0.0;
        List<PurchaseLineItem> lineItems = new ArrayList<>();

        for (ShoppingBasketEntry basketEntry : basketEntries) {
            Merchandise merchandise = merchandiseDao.findById(basketEntry.getMerchandiseId())
                    .orElseThrow(() -> new RuntimeException("Merchandise not found"));
            
            if (merchandise.getInventory() < basketEntry.getQty()) {
                throw new RuntimeException("Insufficient inventory for merchandise: " + merchandise.getTitle());
            }

            merchandise.setInventory(merchandise.getInventory() - basketEntry.getQty());
            merchandiseDao.save(merchandise);

            PurchaseLineItem lineItem = new PurchaseLineItem();
            lineItem.setMerchandiseId(basketEntry.getMerchandiseId());
            lineItem.setQty(basketEntry.getQty());
            lineItem.setUnitCost(merchandise.getCost());
            lineItems.add(lineItem);

            grandTotal += merchandise.getCost() * basketEntry.getQty();
        }

        Purchase purchase = new Purchase();
        purchase.setCustomerId(customerId);
        purchase.setGrandTotal(grandTotal);
        purchase.setCurrentStatus("INITIATED");
        purchase.setPlacedAt(Instant.now());
        purchase = purchaseDao.save(purchase);

        for (PurchaseLineItem item : lineItems) {
            item.setPurchaseId(purchase.getId());
            purchaseLineItemDao.save(item);
        }

        shoppingBasketDao.deleteByCustomerId(customerId);
        return purchase;
    }

    public Purchase fetchPurchase(String purchaseId) {
        return purchaseDao.findById(purchaseId)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));
    }
    
    public Optional<Transaction> fetchPurchaseTransaction(String purchaseId) {
        return transactionDao.findByPurchaseId(purchaseId);
    }
    
    public List<PurchaseLineItem> fetchPurchaseLineItems(String purchaseId) {
        return purchaseLineItemDao.findByPurchaseId(purchaseId);
    }
}
