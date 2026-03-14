package co.istad.customer.rest;

import co.istad.customer.application.CustomerService;
import co.istad.customer.application.dto.create.CreateCustomerRequest;
import co.istad.customer.application.dto.create.CreateCustomerResponse;
import co.istad.customer.application.dto.update.ChangePhoneNumberRequest;
import co.istad.customer.application.dto.update.ChangePhoneNumberResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/customers")
@RestController
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/{customerId}/access")
    public ResponseEntity<Boolean> findCustomerById(
            @PathVariable UUID customerId){


        boolean isUser = customerService.findCustomerById(customerId);

        return ResponseEntity.ok(isUser);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PutMapping
    public CreateCustomerResponse createCustommer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest){
        log.info("Create customer");
        return customerService.createCustomer(createCustomerRequest);
    }

    @PutMapping("/{customerId}/phone-number")
    public ChangePhoneNumberResponse changePhoneNumber(@PathVariable UUID customerId,
                                                     @Valid @RequestBody ChangePhoneNumberRequest changePhoneNumberRequest){
        log.info("Create customer");
        return customerService.changePhoneNumber(customerId, changePhoneNumberRequest);
    }
}
