package co.istad.account.application.ports.output.client;

import co.istad.account.infrastructure.client.dto.CustomerResponse;

import java.util.UUID;

public interface CustomerAcl {
    CustomerResponse getCustomer (UUID customerId);
    Boolean findCustomerById (UUID customerId);
}