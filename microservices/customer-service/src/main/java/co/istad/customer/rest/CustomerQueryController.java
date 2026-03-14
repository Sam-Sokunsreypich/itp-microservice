package co.istad.customer.rest;


import co.istad.customer.application.CustomerQueryService;
import co.istad.customer.application.dto.query.CustomerPageResponse;
import co.istad.customer.application.dto.query.CustomerResponse;
import co.istad.customer.application.projection.GetCustomerQuery;
import co.istad.customer.data.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseType;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryController {

    private final CustomerQueryService customerQueryService;



    @GetMapping("/{id}")
    public CustomerResponse getCustomer(@PathVariable UUID id) {
        return customerQueryService.getCustomerById(id);
    }
    @GetMapping
    public CustomerPageResponse getAllCustomers(@RequestParam(defaultValue = "0", required = false) int pageNumber,
                                                      @RequestParam(defaultValue = "5", required = false) int pageSize) {

       return customerQueryService.getAllCustomers(pageNumber, pageSize);

    }



    @GetMapping("/{customerId}/histrories")
    public List<?> getCustomerHistory(@PathVariable UUID customerId) {

        return customerQueryService.getCustomerHistory(customerId);

    }


}
