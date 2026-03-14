package co.istad.customer.application.dto.create;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.common.domain.valueobject.CustomerSegmentId;
import co.istad.customer.domain.valueobject.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateCustomerRequest(

        CustomerName name,

        CustomerEmail email,

        LocalDate dob,

        CustomerGender gender,

        Kyc kyc,

        Address address,

        @NotNull
        Contact contact,

        String phoneNumber,

        CustomerSegmentId customerSegmentId
) {
}
