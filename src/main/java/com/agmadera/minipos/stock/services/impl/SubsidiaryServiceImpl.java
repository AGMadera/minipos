package com.agmadera.minipos.stock.services.impl;

import com.agmadera.minipos.stock.entities.Subsidiary;
import com.agmadera.minipos.stock.enums.StyleSubsidiary;
import com.agmadera.minipos.stock.repositories.SubsidiaryRepository;
import com.agmadera.minipos.company.services.CompanyService;
import com.agmadera.minipos.stock.services.SubsidiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubsidiaryServiceImpl implements SubsidiaryService {

    private final SubsidiaryRepository subsidiaryRepository;
    private final CompanyService companyService;

    @Override
    @Transactional
    public Subsidiary createSubsidiary(Subsidiary subsidiary, UUID uuidCompany) {
        // Asignar la compañía
        var company = companyService.getCompany(uuidCompany);
        subsidiary.setCompany(company);
        // Validar que la dirección no esté duplicada si es necesario
        return subsidiaryRepository.save(subsidiary);
    }

    @Override
    @Transactional(readOnly = true)
    public Subsidiary getSubsidiary(UUID uuid) {
        return subsidiaryRepository.findById(uuid)
                .orElseThrow(() -> new RuntimeException("Subsidiary not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Subsidiary> getSubsidiariesByCompany(UUID companyId) {
        return subsidiaryRepository.findByCompanyUuid(companyId);
    }

    @Override
    @Transactional
    public Subsidiary updateSubsidiary(UUID uuid, Subsidiary updated) {
        Subsidiary subsidiary = getSubsidiary(uuid);
        subsidiary.setName(updated.getName());
        subsidiary.setEmail(updated.getEmail());
        subsidiary.setPhoneNumber(updated.getPhoneNumber());
        subsidiary.setStyleSubsidiary(updated.getStyleSubsidiary());
        subsidiary.setActive(updated.isActive());
        // La dirección se actualiza por separado
        return subsidiaryRepository.save(subsidiary);
    }

    @Override
    @Transactional
    public void deleteSubsidiary(UUID uuid) {
        Subsidiary subsidiary = getSubsidiary(uuid);
        // Verificar si tiene stock antes de eliminar
        if (!subsidiary.getStocks().isEmpty()) {
            throw new RuntimeException("Cannot delete subsidiary with existing stock");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Subsidiary> findActiveSubsidiaries() {
        return subsidiaryRepository.findByActive(true);
    }

    @Override
    public List<SubsidiaryRepository> findByActive(boolean active) {
        return null;
    }

    @Override
    public List<SubsidiaryRepository> findByStyleSubsidiary(StyleSubsidiary style) {
        return null;
    }

    @Override
    public List<SubsidiaryRepository> findByCompanyUuidAndActive(UUID companyId, boolean active) {
        return null;
    }

    @Override
    public List<SubsidiaryRepository> findByCompanyUuidAndNameContainingIgnoreCase(UUID companyId, String name) {
        return null;
    }
}
