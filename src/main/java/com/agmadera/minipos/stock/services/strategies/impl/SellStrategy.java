package com.agmadera.minipos.stock.services.strategies.impl;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.enums.StockMovement;
import com.agmadera.minipos.stock.services.strategies.StockMovementStrategy;
import com.agmadera.minipos.stock.services.util.StockHistoryRecorder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SellStrategy implements StockMovementStrategy {

    private final StockHistoryRecorder historyRecorder;

    @Override
    public void execute(Stock stock, long quantity) {
        if (stock.getUnitsInStock() < quantity) {
            throw new RuntimeException("Insufficient stock for sale");
        }
        stock.setUnitsInStock(stock.getUnitsInStock() - quantity);
        stock.setUnitsSold(stock.getUnitsSold() + quantity);
        historyRecorder.record(stock, quantity, StockMovement.SELL);
    }

}
