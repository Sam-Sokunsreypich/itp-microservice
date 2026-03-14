package co.istad.account.dataaccess.adapter;

import co.istad.account.application.ports.output.client.CustomerAcl;
import co.istad.account.infrastructure.client.CustomerClient;
import co.istad.account.infrastructure.client.dto.CustomerResponse;
//import co.istad.account.infrastructure.client.mapper.CustomerClientMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerAclHttpInterfaceImpl implements CustomerAcl {
    private final CustomerClient customerClient;
//    private final CustomerClientMapper customerClientMapper;

    @Override
    public CustomerResponse getCustomer(UUID customerId) {
        try {
            var external = customerClient.getCustomerById(customerId);

            String fullName = null;

            if (external.name() != null) {
                fullName = external.name().familyName() + " " +
                        external.name().givenName();
            }

            return new CustomerResponse(
                    external.customerId(),
                    fullName,
                    external.phoneNumber()
            );

        } catch (Exception e) {
            log.error("Failed to fetch customer with ID: {}", customerId, e);
            throw new RuntimeException("Customer service unavailable");
        }
    }

    @Override
    public Boolean findCustomerById(UUID customerId) {
        return customerClient.findCustomerById(customerId);
    }


}
