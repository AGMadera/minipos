package com.agmadera.minipos.stock.services.notifications;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.services.events.StockMaximumExceededEvent;
import com.agmadera.minipos.stock.services.events.StockMinimumReachedEvent;
import com.agmadera.minipos.stock.services.events.StockZeroEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class WebhookNotifier {
    //private final WebClient.Builder webClientBuilder;
    private final RestClient restClient;


    @Value("${stock.webhook.url:}")
    private String webhookUrl;

    @Value("${stock.webhook.enabled:false}")
    private boolean enabled;

    @Async("webhookExecutor")
    @EventListener
    public void onMinimumReached(StockMinimumReachedEvent event) {
        sendAlert(event.getStock(), "MINIMUM_REACHED", Map.of(
                "minimumUnits", event.getMinimumUnits(),
                "currentUnits", event.getCurrentUnits()
        ));
    }

    @Async("webhookExecutor")
    @EventListener
    public void onZero(StockZeroEvent event) {
        sendAlert(event.getStock(), "ZERO_STOCK", Map.of(
                "currentUnits", event.getCurrentUnits()
        ));
    }

    @Async("webhookExecutor")
    @EventListener
    public void onMaximumExceeded(StockMaximumExceededEvent event) {
        sendAlert(event.getStock(), "MAXIMUM_EXCEEDED", Map.of(
                "maximumUnits", event.getMaximumUnits(),
                "currentUnits", event.getCurrentUnits()
        ));
    }

    private void sendAlert(Stock stock, String alertType, Map<String, Object> extra) {
        if (!enabled || webhookUrl == null || webhookUrl.isBlank()) {
            log.debug("Webhook disabled or URL not configured. Alert not sent.");
            return;
        }

        Map<String, Object> payload = Map.of(
                "alertType", alertType,
                "timestamp", LocalDateTime.now().toString(),
                "stockId", stock.getUuid().toString(),
                "productId", stock.getProduct().getUuid().toString(),
                "productName", stock.getProduct().getName(),
                "subsidiaryId", stock.getSubsidiary().getUuid().toString(),
                "subsidiaryName", stock.getSubsidiary().getName(),
                "unitsInStock", stock.getUnitsInStock(),
                "extra", extra
        );

        try {
            //webClientBuilder.build()
            restClient
                    .post()
                    .uri(webhookUrl)
                    .header("Content-Type", "application/json")
                    //.bodyValue(payload)
                    .body(payload)
                    .retrieve()
                    //.bodyToMono(Void.class)
                    //.doOnError(e -> log.error("Webhook error for stock {}: {}", stock.getUuid(), e.getMessage()))
                    //.onErrorResume(e -> Mono.empty())
                    //.subscribe();
                    .toBodilessEntity();
        }catch (Exception e){
            log.error("Webhook error", e);
        }

    }
}
