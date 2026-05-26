package com.agmadera.minipos.stock.entities;

import com.agmadera.minipos.stock.enums.ProductType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "product_type", discriminatorType = DiscriminatorType.STRING)
public abstract class ProductBase {

    @Id
    @GeneratedValue
    private UUID uuid;
    private String name;
    private BigDecimal referenceCost;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY )
    private List<Compatible> compatibles= new ArrayList<>();
    @Column(unique = true)
    private String sku;
    private String brand;
    private String color;
    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", insertable = false, updatable = false)
    private ProductType productType;
    @OneToMany(mappedBy = "product")
    private List<Stock> stocks = new ArrayList<>();

    @Version
    private Long version;
}
