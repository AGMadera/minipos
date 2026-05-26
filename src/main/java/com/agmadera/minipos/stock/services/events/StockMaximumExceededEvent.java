package com.agmadera.minipos.stock.services.events;

import com.agmadera.minipos.stock.entities.Stock;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.Clock;

@Getter
public class StockMaximumExceededEvent extends ApplicationEvent {
    private final Stock stock;
    private final long currentUnits;
    private final long maximumUnits;

    public StockMaximumExceededEvent(Object source, Stock stock) {
        super(source);
        this.stock=stock;
        this.currentUnits=stock.getUnitsInStock();
        this.maximumUnits=stock.getMaximumUnits();
    }
}
