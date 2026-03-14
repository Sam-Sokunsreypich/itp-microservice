package co.istad.customer.application.dto.mapper;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.create.CreateCustomerRequest;
import co.istad.customer.application.dto.query.CustomerPageResponse;
import co.istad.customer.application.dto.query.CustomerResponse;
import co.istad.customer.data.entity.CustomerEntity;
import co.istad.customer.domain.command.CreateCustomerCommand;
import co.istad.customer.domain.event.CustomerCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface CustomerApplicationMapper {

    CustomerResponse customerEntityToCustomerResponse(CustomerEntity customerEntity);

    CreateCustomerCommand createCustomerRequestToCreateCustomerCommand(CustomerId customerId, CreateCustomerRequest createCustomerRequest);

    CustomerPageResponse customerResponseToCustomerPageResponse(CustomerResponse customerResponse);

    @Mapping(source = "customerId.value", target="customerId" )
//@Mapping(source = "customerId.value", target="customerId")
    CustomerEntity customerCreatedEventToCustomerEntity(CustomerCreatedEvent customerCreatedEvent);
}
