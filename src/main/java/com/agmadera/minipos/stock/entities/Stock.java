package com.agmadera.minipos.stock.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Stock {
    @Id
    @GeneratedValue
    private UUID uuid;
    private long unitsSold;
    private long unitsInStock;
    private long shrinkage;
    private long minimumUnits;
    private long maximumUnits;
    @Version
    private long version;
    @OneToMany(mappedBy = "stock", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StockHistory> stockHistories = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductBase product;

    @ManyToOne
    @JoinColumn(name = "subsidiary_id")
    private Subsidiary subsidiary;

}
