
package com.reviva.core.organization;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Transactional
    public Organization create(Organization organization) {

        if (organizationRepository.existsByDocumentNumber(
                organization.getDocumentNumber())) {

            throw new OrganizationAlreadyExistsException(
                    "Já existe uma organização cadastrada com este documento."
            );
        }

        return organizationRepository.save(organization);
    }

    @Transactional(readOnly = true)
    public List<Organization> findAll() {
        return organizationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Organization findById(Long id) {
        return organizationRepository.findById(id)
                .orElseThrow(() -> new OrganizationNotFoundException(
                        "Organização não encontrada."
                ));
    }
}
