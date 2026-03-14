package co.istad.customer.application;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.create.CreateCustomerRequest;
import co.istad.customer.application.dto.create.CreateCustomerResponse;
import co.istad.customer.application.dto.mapper.CustomerApplicationMapper;
import co.istad.customer.application.dto.update.ChangePhoneNumberRequest;
import co.istad.customer.application.dto.update.ChangePhoneNumberResponse;
import co.istad.customer.data.repository.CustomerRepository;
import co.istad.customer.domain.command.ChangePhoneNumberCommand;
import co.istad.customer.domain.command.CreateCustomerCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerApplicationMapper customerMapper;
    private final CommandGateway commandGateway;
    private final CustomerRepository customerRepository;


    @Override
    public ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberRequest changePhoneNumberRequest) {

        // 1. Transfer data from request to command
        ChangePhoneNumberCommand changePhoneNumberCommand = ChangePhoneNumberCommand.builder()
                .customerId(new CustomerId(customerId))
                .phoneNumber(changePhoneNumberRequest.phoneNumber())
                .build();
        log.info("ChangePhoneNumberCommand: {}", changePhoneNumberCommand);

        UUID result = commandGateway.sendAndWait(changePhoneNumberCommand);

        return ChangePhoneNumberResponse.builder()
                .customerId(customerId)
                .phoneNumber(changePhoneNumberCommand.phoneNumber())
                .message("Phone number changed successfully")
                .build();
    }


    @Override
    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {

        // 1. Transfer data from request to command
        CreateCustomerCommand createCustomerCommand = customerMapper
                .createCustomerRequestToCreateCustomerCommand(new CustomerId(UUID.randomUUID()), createCustomerRequest);
        log.info("CreateCustomerCommand: {}", createCustomerCommand);

        // 2. Invoke and handle Axon command gateway
        CustomerId result = commandGateway.sendAndWait(createCustomerCommand);
        log.info("CommandGateway Result: {}", result);

        return CreateCustomerResponse.builder()
                .customerId(createCustomerCommand.customerId().getValue())
                .message("Customer saved successfully")
                .build();
//        return null;
    }

    @Override
    public Boolean findCustomerById(UUID customerId) {
        return customerRepository.findById(customerId).isPresent();
    }

}