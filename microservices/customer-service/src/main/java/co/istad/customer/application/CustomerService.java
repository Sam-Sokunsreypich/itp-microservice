package co.istad.customer.application;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.create.CreateCustomerRequest;
import co.istad.customer.application.dto.create.CreateCustomerResponse;
import co.istad.customer.application.dto.update.ChangePhoneNumberRequest;
import co.istad.customer.application.dto.update.ChangePhoneNumberResponse;
import co.istad.customer.domain.command.ChangePhoneNumberCommand;

import java.util.UUID;

public interface CustomerService {
    ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberRequest changePhoneNumberRequest);
    CreateCustomerResponse createCustomer(CreateCustomerRequest request);
    Boolean findCustomerById(UUID customerId);
}
