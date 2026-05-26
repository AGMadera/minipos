package com.agmadera.minipos.stock.services.strategies.impl;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.enums.StockMovement;
import com.agmadera.minipos.stock.services.strategies.StockMovementStrategy;
import com.agmadera.minipos.stock.services.util.StockHistoryRecorder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShrinkageStrategy implements StockMovementStrategy {
    private final StockHistoryRecorder historyRecorder;
    @Override
    public void execute(Stock stock, long quantity) {
        if (stock.getUnitsInStock() < quantity) {
            throw new RuntimeException("Cannot record shrinkage greater than available stock");
        }
        stock.setUnitsInStock(stock.getUnitsInStock() - quantity);
        stock.setShrinkage(stock.getShrinkage() + quantity);
        historyRecorder.record(stock, quantity, StockMovement.SHRINKAGE);
    }

}
