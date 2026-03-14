package co.istad.customer.domain.aggregate;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.common.domain.valueobject.CustomerSegmentId;
import co.istad.customer.domain.command.ChangePhoneNumberCommand;
import co.istad.customer.domain.command.CreateCustomerCommand;
import co.istad.customer.domain.event.CustomerCreatedEvent;
import co.istad.customer.domain.event.CustomerPhoneNumberChangedEvent;
import co.istad.customer.domain.valueobject.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate(snapshotTriggerDefinition = "customerSnapshotTriggerDefinition")
@NoArgsConstructor
@Getter
@EqualsAndHashCode
public class CustomerAggregate {

    @AggregateIdentifier
    private CustomerId customerId;

    private CustomerName name;
    private CustomerGender gender;
    private CustomerEmail email;
    private LocalDate dob;
    private Kyc kyc;
    private String phoneNumber;
    private Address address;
    private Contact contact;
    private CustomerSegmentId customerSegmentId;

    private List<String> failureMessages;

    //Domain logic for creating customer
    @CommandHandler
  public CustomerAggregate(CreateCustomerCommand createCustomerCommand) {
       //Perform domain logic
       //Publish event
       CustomerCreatedEvent customerCreatedEvent= CustomerCreatedEvent.builder()
               .customerId(createCustomerCommand.customerId())
               .name(createCustomerCommand.name())
               .email(createCustomerCommand.email())
               .gender(createCustomerCommand.gender())
               .dob(createCustomerCommand.dob())
               .kyc(createCustomerCommand.kyc())
               .phoneNumber(createCustomerCommand.phoneNumber())
               .address(createCustomerCommand.address())
               .contact(createCustomerCommand.contact())
               .customerSegmentId(createCustomerCommand.customerSegmentId())
                .build();


        AggregateLifecycle.apply(customerCreatedEvent);
    }

    @CommandHandler
    public void handle(ChangePhoneNumberCommand command) {
        CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent = CustomerPhoneNumberChangedEvent.builder()
                .customerId(command.customerId())
                .phoneNumber(command.phoneNumber())
                .build();

        AggregateLifecycle.apply(customerPhoneNumberChangedEvent);
    }

//    tranfer value to aggregate
   @EventSourcingHandler
   public void on(CustomerCreatedEvent customerCreatedEvent) {
        this.customerId = customerCreatedEvent.customerId();
        this.name = customerCreatedEvent.name();
        this.gender = customerCreatedEvent.gender();
        this.email = customerCreatedEvent.email();
        this.dob = customerCreatedEvent.dob();
        this.kyc = customerCreatedEvent.kyc();
        this.phoneNumber = customerCreatedEvent.phoneNumber();
        this.address = customerCreatedEvent.address();
        this.contact = customerCreatedEvent.contact();
        this.customerSegmentId = customerCreatedEvent.customerSegmentId();

    }
}
