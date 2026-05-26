package com.agmadera.minipos.company.entities;

import com.agmadera.minipos.stock.entities.Address;
import com.agmadera.minipos.stock.entities.Subsidiary;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Company {
    @Id
    @GeneratedValue
    private UUID uuid;
    private String name;
    private String legalName;
    private String officialId;
    private String email;
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "address_id")
    private Address address;
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<Subsidiary> subsidiaries =new ArrayList<>();
}
