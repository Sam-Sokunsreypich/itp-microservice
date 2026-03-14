package co.istad.customer.domain.command;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.common.domain.valueobject.CustomerSegmentId;
import co.istad.customer.domain.valueobject.*;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CreateCustomerCommand(
        CustomerId customerId,
        CustomerName name,
        CustomerGender gender,
        CustomerEmail email,
        LocalDate dob,
        Kyc kyc,
        String phoneNumber,
        Address address,
        Contact contact,
        CustomerSegmentId customerSegmentId
) {
}
