package com.agmadera.minipos.company.services.impl;

import com.agmadera.minipos.company.entities.Company;
import com.agmadera.minipos.company.repositories.CompanyRepository;
import com.agmadera.minipos.company.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    @Transactional
    public Company createCompany(Company company) {
        return companyRepository.save(company);
    }

    @Override
    @Transactional(readOnly = true)
    public Company getCompany(UUID uuid) {
        return companyRepository.findById(uuid).orElseThrow(()-> {
            String errorMsg = String.format("Company not found");
            //log.error(errorMsg);
            return new RuntimeException(errorMsg);
        });
    }

    @Override
    @Transactional(readOnly = true)
    public Company findByOfficialId(String officialId) {
        return companyRepository.findByOfficialId(officialId).orElseThrow(()-> {
            String errorMsg = String.format("Company not found");
            //log.error(errorMsg);
            return new RuntimeException(errorMsg);
        });

    }

    @Override
    @Transactional(readOnly = true)
    public Company findByLegalName(String legalName) {
        return  companyRepository.findByLegalName(legalName).orElseThrow(()-> {
            String errorMsg = String.format("Company not found");
            //log.error(errorMsg);
            return new RuntimeException(errorMsg);
        });

    }

    @Override
    @Transactional(readOnly = true)
    public Company findByEmail(String email) {
        return companyRepository.findByEmail(email).orElseThrow(()-> {
            String errorMsg = String.format("Company not found");
            //log.error(errorMsg);
            return new RuntimeException(errorMsg);
        });
    }

    @Override
    @Transactional
    public Company updateCompany(UUID uuid, Company updatedCompany) {
        Company companyDb = getCompany(uuid);
        companyDb.setName(updatedCompany.getName());

        return companyRepository.save(companyDb);
    }

    @Override
    @Transactional
    public void deleteCompany(UUID uuid) {
        Company company = getCompany(uuid);
        companyRepository.delete(company);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Company> findByNameContainingIgnoreCase(String name) {
        return companyRepository.findByNameContainingIgnoreCase(name);
        //return null;
    }
}
