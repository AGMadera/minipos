package com.agmadera.minipos.stock.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Compatible {

    @Id
    @GeneratedValue
    private UUID uuid;
    private String name;
    private String notice;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private ProductBase product;
}
