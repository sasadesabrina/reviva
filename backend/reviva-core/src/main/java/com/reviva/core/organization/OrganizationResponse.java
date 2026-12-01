
package com.reviva.core.organization;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrganizationResponse(
        Long id,
        String name,
        String documentNumber,
        OrganizationType organizationType,
        String email,
        String phone,
        String addressLine,
        String city,
        String stateCode,
        String postalCode,
        BigDecimal latitude,
        BigDecimal longitude,
        OrganizationStatus status,
        LocalDateTime createdAt
) {

    public static OrganizationResponse from(Organization organization) {
        return new OrganizationResponse(
                organization.getId(),
                organization.getName(),
                organization.getDocumentNumber(),
                organization.getOrganizationType(),
                organization.getEmail(),
                organization.getPhone(),
                organization.getAddressLine(),
                organization.getCity(),
                organization.getStateCode(),
                organization.getPostalCode(),
                organization.getLatitude(),
                organization.getLongitude(),
                organization.getStatus(),
                organization.getCreatedAt()
        );
    }
}
