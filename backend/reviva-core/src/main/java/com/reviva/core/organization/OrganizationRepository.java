package com.reviva.core.organization;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    Optional<Organization> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);
}
