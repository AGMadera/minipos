package com.agmadera.minipos.stock.services.threshold;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.services.events.StockMaximumExceededEvent;
import com.agmadera.minipos.stock.services.events.StockMinimumReachedEvent;
import com.agmadera.minipos.stock.services.events.StockZeroEvent;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class StockThresholdEvaluator {
    private final ApplicationEventPublisher eventPublisher;

    public void evaluate(Stock stock){
        long units = stock.getUnitsInStock();
        long min = stock.getMinimumUnits();
        long max = stock.getMaximumUnits();

        if (units <= min) {
            log.info("Stock {} reached minimum: {} <= {}", stock.getUuid(), units, min);
            eventPublisher.publishEvent(new StockMinimumReachedEvent(this, stock));
        }
        if (units == 0) {
            log.info("Stock {} reached zero", stock.getUuid());
            eventPublisher.publishEvent(new StockZeroEvent(this, stock));
        }
        if (max > 0 && units > max) {
            log.info("Stock {} exceeded maximum: {} > {}", stock.getUuid(), units, max);
            eventPublisher.publishEvent(new StockMaximumExceededEvent(this, stock));
        }
    }
}
