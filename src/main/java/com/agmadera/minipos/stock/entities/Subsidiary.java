package com.agmadera.minipos.stock.entities;

import com.agmadera.minipos.company.entities.Company;
import com.agmadera.minipos.stock.enums.StyleSubsidiary;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Subsidiary {

    @Id
    @GeneratedValue
    private UUID uuid;

    private String name;
    private String email;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "address_id")
    private Address address;

    private String phoneNumber;

    @OneToMany(mappedBy = "subsidiary", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SocialNetwork> socialNetworks= new ArrayList<>();

    @OneToMany(mappedBy = "subsidiary",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Stock> stocks = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    private StyleSubsidiary styleSubsidiary;
    private boolean active;


}
