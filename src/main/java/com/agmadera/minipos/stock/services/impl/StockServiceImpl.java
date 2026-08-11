package com.agmadera.minipos.stock.services.impl;

import com.agmadera.minipos.stock.entities.Stock;
import com.agmadera.minipos.stock.enums.StockMovement;
import com.agmadera.minipos.stock.repositories.StockRepository;
import com.agmadera.minipos.stock.services.StockService;
import com.agmadera.minipos.stock.services.threshold.StockThresholdEvaluator;
import com.agmadera.minipos.stock.services.util.StockHistoryRecorder;
import com.agmadera.minipos.stock.services.strategies.StockMovementStrategy;
import com.agmadera.minipos.stock.services.util.StockTransferValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final Map<StockMovement, StockMovementStrategy> strategies;
    private final StockHistoryRecorder historyRecorder;
    private final StockThresholdEvaluator thresholdEvaluator;
    private final StockTransferValidator stockTransferValidator;


    //@Transactional
    private Stock executeMovement(UUID stockId, StockMovement movement, long quantity) {
        Stock stock = getStock(stockId);
        StockMovementStrategy strategy = strategies.get(movement);
        if (strategy == null) {
            log.error("No strategy found for movement: "+ movement);
            throw new RuntimeException("No strategy found for movement: " + movement);
        }
        strategy.execute(stock, quantity);
        Stock saved = stockRepository.save(stock);
        thresholdEvaluator.evaluate(saved);
        return saved;
    }

    @Override
    @Transactional
    public Stock createStock(Stock stock) {
        Stock saved = stockRepository.save(stock);
        if (saved.getUnitsInStock() > 0) {
            historyRecorder.record(saved, saved.getUnitsInStock(), StockMovement.PURCHASE);
        }
        log.info("stock created: "+stock.getUuid());
        return saved;

    }

    @Override
    @Transactional(readOnly = true)
    public Stock getStock(UUID uuid) {
        return stockRepository.findById(uuid).orElseThrow(()->{
                log.error("Stock not found");
                return new RuntimeException("Stock not found");
        });
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> getStockBySubsidiary(UUID subsidiaryId) {
        return stockRepository.findBySubsidiaryUuid(subsidiaryId);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Stock> getStockByProduct(UUID productId) {
        return stockRepository.findByProductUuid(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Stock getStockBySubsidiaryAndProduct(UUID subsidiaryId, UUID productId) {
        return stockRepository.findBySubsidiaryUuidAndProductUuid(subsidiaryId,productId).orElseThrow(()->
                new RuntimeException("Product ID and Subsidiary ID not found"));

    }

    @Override
    @Transactional
    public Stock sellUnits(UUID stockId, long quantity) {

        return executeMovement(stockId, StockMovement.SELL, quantity);

    }

    @Override
    @Transactional
    public Stock purchaseUnits(UUID stockId, long quantity) {

        return executeMovement(stockId, StockMovement.PURCHASE, quantity);

    }

    @Override
    @Transactional
    public Stock registerShrinkage(UUID stockId, long quantity) {

        return executeMovement(stockId, StockMovement.SHRINKAGE, quantity);
    }

    @Override
    public List<Stock> getLowStock() {
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> getLowStockBySubsidiary(UUID subsidiaryId) {
        return stockRepository.findLowStockBySubsidiary(subsidiaryId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> getLowStockByCompany(UUID companyId) {
        return stockRepository.findLowStockByCompany(companyId);
    }

    @Override
    @Transactional
    public void transferUnits(UUID fromStockId, UUID toStockId, long quantity) {
        Stock fromStock = getStock(fromStockId);
        Stock toStock = getStock(toStockId);
        stockTransferValidator.validate(fromStock,toStock,quantity);

        // Realizar transferencia atómicamente
        fromStock.setUnitsInStock(fromStock.getUnitsInStock() - quantity);
        toStock.setUnitsInStock(toStock.getUnitsInStock() + quantity);

        // Registrar historial en ambos stocks
        historyRecorder.record(fromStock, quantity, StockMovement.TRANSFER_OUT);
        historyRecorder.record(toStock, quantity, StockMovement.TRANSFER_IN);


        stockRepository.save(fromStock);
        stockRepository.save(toStock);

        thresholdEvaluator.evaluate(fromStock);
        thresholdEvaluator.evaluate(toStock);
    }

}
