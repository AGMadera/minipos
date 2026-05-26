package com.agmadera.minipos.stock.entities;


import com.agmadera.minipos.company.entities.Company;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Address {
    @Id
    @GeneratedValue
    private UUID uuid;

    private String street;
    private String exteriorNum;
    private String state;
    private String zipCode;
    private String countyTownship;

    //Optionals
    private String interiorNum;
    private String reference1;
    private String reference2;

    @OneToMany(mappedBy = "address")
    private List<Company> companies = new ArrayList<>();

    @OneToMany(mappedBy = "address")
    private List<Subsidiary> subsidiaries = new ArrayList<>();


}
