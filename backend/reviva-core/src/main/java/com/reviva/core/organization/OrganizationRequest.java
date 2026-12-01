
package com.reviva.core.organization;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record OrganizationRequest(

        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 150)
        String name,

        @NotBlank(message = "O documento é obrigatório.")
        @Size(max = 20)
        String documentNumber,

        @NotNull(message = "O tipo da organização é obrigatório.")
        OrganizationType organizationType,

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "Informe um e-mail válido.")
        @Size(max = 254)
        String email,

        @Size(max = 30)
        String phone,

        @Size(max = 200)
        String addressLine,

        @NotBlank(message = "A cidade é obrigatória.")
        @Size(max = 100)
        String city,

        @NotBlank(message = "O estado é obrigatório.")
        @Size(min = 2, max = 2)
        String stateCode,

        @Size(max = 12)
        String postalCode,

        BigDecimal latitude,

        BigDecimal longitude
) {
}
