package com.agmadera.minipos.stock.services.strategies.impl;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.enums.StockMovement;
import com.agmadera.minipos.stock.services.strategies.StockMovementStrategy;
import com.agmadera.minipos.stock.services.util.StockHistoryRecorder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PurchaseStrategy implements StockMovementStrategy {
    private final StockHistoryRecorder historyRecorder;
    @Override
    public void execute(Stock stock, long quantity) {
        /*Stock stock = getStock(stockId);
        stock.setUnitsInStock(stock.getUnitsInStock() + quantity);
*/
        stock.setUnitsInStock(stock.getUnitsInStock() + quantity);
        historyRecorder.record(stock, quantity, StockMovement.PURCHASE);
    }

}
