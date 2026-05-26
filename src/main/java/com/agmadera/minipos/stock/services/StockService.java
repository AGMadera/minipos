package com.agmadera.minipos.stock.services;

import com.agmadera.minipos.stock.entities.Stock;

import java.util.List;
import java.util.UUID;

public interface StockService {


    Stock createStock(Stock stock);
    Stock getStock(UUID uuid);
    List<Stock> getStockBySubsidiary(UUID subsidiaryId);
    List<Stock> getStockByProduct(UUID productId);
    Stock getStockBySubsidiaryAndProduct(UUID subsidiaryId, UUID productId);
    // Registrar una venta
    Stock sellUnits(UUID stockId, long quantity);
    // Registrar compra/reabastecimiento
    Stock purchaseUnits(UUID stockId, long quantity);
    // Registrar merma (shrinkage)
    Stock registerShrinkage(UUID stockId, long quantity);
    // Obtener stock bajo
    List<Stock> getLowStock() ;
    List<Stock> getLowStockBySubsidiary(UUID subsidiaryId);
    List<Stock> getLowStockByCompany(UUID companyId);
    void transferUnits(UUID fromStockId, UUID toStockId, long quantity);

}
