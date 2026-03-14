package co.istad.account.infrastructure.client;

import co.istad.account.infrastructure.client.dto.CustomerExternalResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.UUID;

@HttpExchange("/api/customers")
public interface CustomerClient {

    @GetExchange("/{id}")
    CustomerExternalResponse getCustomerById(@PathVariable UUID id);

    @GetExchange("/{customerId}/access")
    Boolean findCustomerById (@PathVariable UUID customerId);
}
