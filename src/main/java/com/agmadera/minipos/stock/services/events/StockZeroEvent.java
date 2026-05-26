package com.agmadera.minipos.stock.services.events;

import com.agmadera.minipos.stock.entities.Stock;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class StockZeroEvent extends ApplicationEvent {
    private final Stock stock;
    private final long currentUnits;

    public StockZeroEvent(Object source, Stock stock) {
        super(source);
        this.stock = stock;
        this.currentUnits = stock.getUnitsInStock();
    }
}
