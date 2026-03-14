package co.istad.customer.domain.aggregate;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.create.CreateCustomerResponse;
import co.istad.customer.domain.valueobject.CustomerName;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Aggregate
@NoArgsConstructor
@Getter
@EqualsAndHashCode
public class CustomerSegmentAggregate {
    @AggregateIdentifier
    private CustomerId customerId;

    private CustomerName name;
}
