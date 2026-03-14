package co.istad.customer.rest;


import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.mapper.CustomerApplicationMapper;
import co.istad.customer.application.dto.query.CustomerPageResponse;
import co.istad.customer.application.dto.query.CustomerResponse;
import co.istad.customer.application.projection.GetCustomerQuery;
import co.istad.customer.data.entity.CustomerEntity;
import co.istad.customer.data.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;
    private final CustomerApplicationMapper customerApplicationMapper;

    @QueryHandler
    public CustomerResponse handle(CustomerId customerId) {
        CustomerEntity customerEntity = customerRepository.findById(customerId.getValue()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        return CustomerResponse.builder()
                .customerId(customerEntity.getCustomerId())
//                .name(customerEntity.getName())
                .phoneNumber(customerEntity.getPhoneNumber())
                .build();
    }

    @QueryHandler
    public CustomerPageResponse handler (GetCustomerQuery getCustomerQuery) {
        Pageable pageable = PageRequest.of(
                getCustomerQuery.getPageNumber(),
                getCustomerQuery.getPageSize(),
                Sort.by(Sort.Direction.DESC,"dob")
        );
        Page<CustomerResponse> customerResponses = getCustomerResponses(pageable);


        return new CustomerPageResponse(
                customerResponses.getContent(),
                customerResponses.getNumber(),
                customerResponses.getSize(),
                customerResponses.getTotalElements(),
                customerResponses.getTotalPages()
        );
    }

    private Page<CustomerResponse> getCustomerResponses(Pageable pageable) {
        Page <CustomerEntity> customerEntities = customerRepository.findAll(pageable);

        Page <CustomerResponse> customerResponses = customerEntities.map(customerApplicationMapper::customerEntityToCustomerResponse);
        return customerResponses;
    }
}
