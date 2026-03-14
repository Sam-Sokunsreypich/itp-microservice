package co.istad.customer.application;

import co.istad.customer.application.dto.query.CustomerPageResponse;
import co.istad.customer.application.dto.query.CustomerResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


public interface CustomerQueryService {

    CustomerPageResponse getAllCustomers(int pageNumber, int pageSize);
    List<?> getCustomerHistory(UUID customerId);
    CustomerResponse getCustomerById(UUID customerId);

}
