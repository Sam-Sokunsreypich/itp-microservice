package co.istad.customer.application.dto.query;

import co.istad.common.domain.valueobject.CustomerSegmentId;
import co.istad.customer.domain.valueobject.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder
public record CustomerResponse(
        UUID customerId,
        CustomerName name,

        CustomerEmail email,

        LocalDate dob,

        CustomerGender gender,

        Kyc kyc,

        Address address,

        @NotNull
        Contact contact,

        String phoneNumber,

        @NotNull
        CustomerSegmentResponse customerSegment
) {
}
