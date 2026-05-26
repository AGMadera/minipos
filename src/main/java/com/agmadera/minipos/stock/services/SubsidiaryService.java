package com.agmadera.minipos.stock.services;

import com.agmadera.minipos.stock.entities.Subsidiary;
import com.agmadera.minipos.stock.enums.StyleSubsidiary;
import com.agmadera.minipos.stock.repositories.SubsidiaryRepository;

import java.util.List;
import java.util.UUID;

public interface SubsidiaryService {

    Subsidiary createSubsidiary(Subsidiary subsidiary, UUID uuidCompany);
    Subsidiary getSubsidiary(UUID uuid);

    List<Subsidiary> getSubsidiariesByCompany(UUID companyId);

    Subsidiary updateSubsidiary(UUID uuid, Subsidiary updated);

    void deleteSubsidiary(UUID uuid);

    // Otros métodos de búsqueda
    public List<Subsidiary> findActiveSubsidiaries();

    // Subsidiarias activas/inactivas
    List<SubsidiaryRepository> findByActive(boolean active);

    // Por estilo (almacén / sucursal)
    List<SubsidiaryRepository> findByStyleSubsidiary(StyleSubsidiary style);

    // Combinación: por compañía y activas
    List<SubsidiaryRepository> findByCompanyUuidAndActive(UUID companyId, boolean active);

    // Buscar por nombre dentro de una compañía
    List<SubsidiaryRepository> findByCompanyUuidAndNameContainingIgnoreCase(UUID companyId, String name);


}
