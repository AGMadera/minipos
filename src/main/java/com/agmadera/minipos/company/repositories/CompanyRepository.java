package com.agmadera.minipos.company.repositories;

import com.agmadera.minipos.company.entities.Company;
import com.agmadera.minipos.stock.repositories.BaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends BaseRepository<Company> {

    // Buscar por identificador oficial (asumiendo que es único)
    Optional<Company> findByOfficialId(String officialId);

    // Buscar por nombre (contiene, sin distinguir mayúsculas)
    List<Company> findByNameContainingIgnoreCase(String name);

    // Buscar por email exacto
    Optional<Company> findByEmail(String email);

    Optional<Company> findByLegalName(String legalName);

}
