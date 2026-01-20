package com.example.shopkart.logic;

import com.example.shopkart.entity.Merchandise;
import com.example.shopkart.dao.MerchandiseDao;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchandiseManager {
    private final MerchandiseDao merchandiseDao;

    public Merchandise addMerchandise(Merchandise merchandise) {
        return merchandiseDao.save(merchandise);
    }

    public List<Merchandise> fetchAllMerchandise() {
        return merchandiseDao.findAll();
    }
}
