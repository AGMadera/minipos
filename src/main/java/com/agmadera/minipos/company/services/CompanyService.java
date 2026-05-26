package com.agmadera.minipos.company.services;

import com.agmadera.minipos.company.entities.Company;

import java.util.List;
import java.util.UUID;

public interface CompanyService {
    Company createCompany(Company company);
    Company getCompany(UUID uuid);
    Company findByOfficialId (String officialId);
    Company findByLegalName (String legalName);
    Company findByEmail (String email);

    Company updateCompany(UUID uuid, Company updatedCompany);
    void deleteCompany(UUID uuid);


    // Buscar por nombre (contiene, sin distinguir mayúsculas)
    List<Company> findByNameContainingIgnoreCase(String name);



}
