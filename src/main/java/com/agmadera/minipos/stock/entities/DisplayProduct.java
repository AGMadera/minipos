package com.agmadera.minipos.stock.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("DISPLAY")
public class DisplayProduct extends ProductBase{
    private boolean frame;//DISPLAY
    private String quality;//DISPLAY
}
