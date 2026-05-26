package com.agmadera.minipos.stock.repositories;

import com.agmadera.minipos.stock.entities.Subsidiary;
import com.agmadera.minipos.stock.enums.StyleSubsidiary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubsidiaryRepository extends BaseRepository<Subsidiary>{
    // Todas las subsidiarias de una compañía
    List<Subsidiary> findByCompanyUuid(UUID companyId);

    // Subsidiarias activas/inactivas
    List<Subsidiary> findByActive(boolean active);

    // Por estilo (almacén / sucursal)
    List<Subsidiary> findByStyleSubsidiary(StyleSubsidiary style);

    // Combinación: por compañía y activas
    List<Subsidiary> findByCompanyUuidAndActive(UUID companyId, boolean active);

    // Buscar por nombre dentro de una compañía
    List<Subsidiary> findByCompanyUuidAndNameContainingIgnoreCase(UUID companyId, String name);
}
