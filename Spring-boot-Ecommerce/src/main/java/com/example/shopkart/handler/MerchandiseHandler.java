package com.example.shopkart.handler;

import com.example.shopkart.entity.Merchandise;
import com.example.shopkart.logic.MerchandiseManager;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/merchandise")
@RequiredArgsConstructor
public class MerchandiseHandler {
    private final MerchandiseManager merchandiseManager;

    @PostMapping
    public Merchandise addMerchandise(@RequestBody Merchandise merchandise) {
        return merchandiseManager.addMerchandise(merchandise);
    }

    @GetMapping
    public List<Merchandise> fetchAllMerchandise() {
        return merchandiseManager.fetchAllMerchandise();
    }
}
