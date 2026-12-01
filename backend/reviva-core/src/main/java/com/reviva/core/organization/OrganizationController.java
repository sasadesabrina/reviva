
package com.reviva.core.organization;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {

    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrganizationResponse create(
            @Valid @RequestBody OrganizationRequest request) {

        Organization organization = new Organization();

        organization.setName(request.name());
        organization.setDocumentNumber(request.documentNumber());
        organization.setOrganizationType(request.organizationType());
        organization.setEmail(request.email());
        organization.setPhone(request.phone());
        organization.setAddressLine(request.addressLine());
        organization.setCity(request.city());
        organization.setStateCode(request.stateCode());
        organization.setPostalCode(request.postalCode());
        organization.setLatitude(request.latitude());
        organization.setLongitude(request.longitude());

        Organization created = organizationService.create(organization);

        return OrganizationResponse.from(created);
    }

    @GetMapping
    public List<OrganizationResponse> findAll() {
        return organizationService.findAll()
                .stream()
                .map(OrganizationResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public OrganizationResponse findById(@PathVariable Long id) {
        return OrganizationResponse.from(
                organizationService.findById(id)
        );
    }
}
