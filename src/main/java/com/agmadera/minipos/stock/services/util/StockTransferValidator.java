package com.agmadera.minipos.stock.services.util;

import com.agmadera.minipos.stock.entities.Stock;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StockTransferValidator {
    public void validate(Stock fromStock, Stock toStock, long quantity){
        if (fromStock.getUuid().equals(toStock.getUuid())) {
            throw new RuntimeException("Cannot transfer to the same stock");
        }
        if (!fromStock.getProduct().getUuid().equals(toStock.getProduct().getUuid())) {
            throw new RuntimeException("Cannot transfer between different products");
        }
        if (fromStock.getUnitsInStock() < quantity) {
            throw new RuntimeException("Insufficient stock in origin");
        }
    }

}
