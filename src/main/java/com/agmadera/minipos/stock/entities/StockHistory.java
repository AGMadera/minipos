package com.agmadera.minipos.stock.entities;

import com.agmadera.minipos.stock.enums.StockMovement;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
public class StockHistory {

    @Id
    @GeneratedValue
    private UUID uuid;
    private LocalDateTime entryDate;
    private long units;
    private StockMovement stockMovement;
    @ManyToOne
    @JoinColumn(name = "stock_id")
    private Stock stock;
}
