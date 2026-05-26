package com.agmadera.minipos.stock.services.util;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.entities.StockHistory;
import com.agmadera.minipos.stock.enums.StockMovement;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class StockHistoryRecorder {

    public void record(Stock stock, long quantity, StockMovement movement) {
        StockHistory history = new StockHistory();
        history.setEntryDate(LocalDateTime.now());
        history.setUnits(quantity);
        history.setStockMovement(movement);
        history.setStock(stock);
        stock.getStockHistories().add(history);
    }

}
