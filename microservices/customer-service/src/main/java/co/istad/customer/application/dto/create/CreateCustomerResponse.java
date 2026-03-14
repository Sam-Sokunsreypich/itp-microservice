package co.istad.customer.application.dto.create;

import co.istad.common.domain.valueobject.CustomerId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record CreateCustomerResponse(
    @NotNull
    UUID customerId,
    @NotBlank
    String message
) {
}
