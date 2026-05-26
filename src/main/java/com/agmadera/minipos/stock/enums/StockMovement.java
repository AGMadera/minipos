package com.agmadera.minipos.stock.enums;

public enum StockMovement {
    PURCHASE,
    SELL,
    ADJUSTMENT,
    SHRINKAGE,
    TRANSFER_OUT, // Salida por transferencia a otra sucursal
    TRANSFER_IN   // Entrada por transferencia desde otra sucursal
}
