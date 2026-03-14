package co.istad.account.application;

import co.istad.account.application.dto.mapper.AccountApplicationMapper;
import co.istad.account.dataaccess.entity.AccountEntity;
import co.istad.account.dataaccess.entity.AccountTypeEntity;
import co.istad.account.dataaccess.entity.CustomerEntity;
import co.istad.account.dataaccess.repository.AccountRepository;
import co.istad.account.dataaccess.repository.AccountTypeRepository;
import co.istad.account.dataaccess.repository.CustomerRepository;
import co.istad.account.domain.event.AccountFrozenEvent;
import co.istad.account.domain.event.MoneyDepositedEvent;
import co.istad.account.domain.event.MoneyWithdrawnEvent;
import co.istad.account.application.ports.output.client.CustomerAcl;
import co.istad.account.infrastructure.client.dto.CustomerResponse;
import co.istad.common.domain.event.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class AccountListener {

    private final AccountApplicationMapper accountApplicationMapper;
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final CustomerAcl customerAcl;

    @EventHandler
    public void on(AccountCreatedEvent accountCreatedEvent) {
        log.info("CustomerCreatedEvent: {}", accountCreatedEvent);

//        AccountEntity accountEntity = accountApplicationMapper.accountCreatedEventToAccountEntity(accountCreatedEvent);
//        log.info("AccountEntity: {}", accountEntity);


        // --- 1. Handle CustomerEntity ---
        UUID customerId = accountCreatedEvent.customerId().getValue();
        CustomerEntity customerEntity = customerRepository.findById(customerId)
                .orElseGet(() -> {
                    CustomerEntity customer = new CustomerEntity();
                    customer.setCustomerId(customerId);
                    customer.setCustomerName("Unknown"); // default, or map if available
                    customer.setPhoneNumber("Unknown");
                    return customerRepository.save(customer);
                });
        AccountTypeEntity accountTypeEntity = accountTypeRepository.findByAccountTypeCode(accountCreatedEvent.accountTypeCode()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Type Not Found"));

                CustomerResponse customerResponse = customerAcl.getCustomer(accountCreatedEvent.customerId().getValue());
        log.info("Input customerId: {}",accountCreatedEvent.customerId().getValue());

        // --- 4. Handle AccountEntity ---
        AccountEntity accountEntity = accountApplicationMapper.accountCreatedEventToAccountEntity(accountCreatedEvent);
        if(customerResponse != null) {
            accountEntity.setCustomerId(customerEntity.getCustomerId());
        }else{
            log.info("set customerId not null");
            accountEntity.setCustomerId(customerResponse.customerId());
        }
        accountEntity.setAccountStatus(accountCreatedEvent.accountStatus());
        accountEntity.setBranchId(accountCreatedEvent.branchId().value());
        accountEntity.setAccountType(accountTypeEntity);

        accountRepository.save(accountEntity);

    }

    @EventHandler
    public void on (MoneyDepositedEvent moneyDepositedEvent) {

        log.info("MoneyDepositedEvent: {}", moneyDepositedEvent);
        AccountEntity account = accountRepository.findById(moneyDepositedEvent.accountId().value())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(moneyDepositedEvent.newBalance());
        accountRepository.save(account);

    }

    @EventHandler
    public void on (MoneyWithdrawnEvent moneyWithdrawnEvent) {

        log.info("MoneyWithdrawnEvent: {}", moneyWithdrawnEvent);
        AccountEntity account = accountRepository.findById(moneyWithdrawnEvent.accountId().value())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(moneyWithdrawnEvent.newBalance());
        accountRepository.save(account);

    }

    @EventHandler
    public void on (AccountFrozenEvent accountFrozenEvent){
        log.info("AccountFrozenEvent: {}", accountFrozenEvent);

        AccountEntity accountEntity = accountRepository.findById(accountFrozenEvent.accountId().value())
                .orElseThrow(()-> new RuntimeException("Account not fount"));

        accountEntity.setAccountStatus(accountFrozenEvent.newStates());
        accountRepository.save(accountEntity);
    }

}
