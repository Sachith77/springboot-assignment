package com.example.shopkart.logic;

import com.example.shopkart.entity.ShoppingBasketEntry;
import com.example.shopkart.entity.Merchandise;
import com.example.shopkart.dao.ShoppingBasketDao;
import com.example.shopkart.dao.MerchandiseDao;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShoppingBasketManager {
    private final ShoppingBasketDao shoppingBasketDao;
    private final MerchandiseDao merchandiseDao;

    public ShoppingBasketEntry addItemToBasket(String customerId, String merchandiseId, Integer qty) {
        Optional<Merchandise> merchandiseOpt = merchandiseDao.findById(merchandiseId);
        if (merchandiseOpt.isEmpty()) {
            throw new RuntimeException("Merchandise not found");
        }

        if (merchandiseOpt.get().getInventory() < qty) {
            throw new RuntimeException("Insufficient inventory");
        }

        Optional<ShoppingBasketEntry> existingEntry = shoppingBasketDao.findByCustomerIdAndMerchandiseId(customerId, merchandiseId);
        if (existingEntry.isPresent()) {
            ShoppingBasketEntry entry = existingEntry.get();
            entry.setQty(entry.getQty() + qty);
            return shoppingBasketDao.save(entry);
        } else {
            ShoppingBasketEntry newEntry = new ShoppingBasketEntry();
            newEntry.setCustomerId(customerId);
            newEntry.setMerchandiseId(merchandiseId);
            newEntry.setQty(qty);
            return shoppingBasketDao.save(newEntry);
        }
    }

    public List<ShoppingBasketEntry> retrieveBasket(String customerId) {
        return shoppingBasketDao.findByCustomerId(customerId);
    }

    public void emptyBasket(String customerId) {
        shoppingBasketDao.deleteByCustomerId(customerId);
    }
}
