package com.agmadera.minipos.stock.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class SocialNetwork {
    @Id
    @GeneratedValue
    private UUID uuid;
    private String name;
    private String userSocialnetwork;
    @ManyToOne
    private Subsidiary subsidiary;
}
