package com.agmadera.minipos.stock.services.events;

import com.agmadera.minipos.stock.entities.Stock;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class StockMinimumReachedEvent extends ApplicationEvent {

    private final Stock stock;
    private final long currentUnits;
    private final long minimumUnits;

    public StockMinimumReachedEvent(Object source, Stock stock){
        super(source);

        this.stock = stock;
        this.currentUnits = stock.getUnitsInStock();
        this.minimumUnits = stock.getMinimumUnits();
    }
}
