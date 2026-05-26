package com.agmadera.minipos.stock.services.strategies;

import com.agmadera.minipos.stock.entities.Stock;

@FunctionalInterface
public interface StockMovementStrategy {
    void execute(Stock stock, long quantity);
}
