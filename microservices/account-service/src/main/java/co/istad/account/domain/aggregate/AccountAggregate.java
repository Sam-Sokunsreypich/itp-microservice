package co.istad.account.domain.aggregate;

import co.istad.account.domain.command.CreateAccountCommand;
import co.istad.account.domain.command.DepositMoneyCommand;
import co.istad.account.domain.command.FreezeAccountCommand;
import co.istad.account.domain.command.WithdrawMoneyCommand;
import co.istad.account.domain.event.AccountFrozenEvent;
import co.istad.account.domain.event.MoneyDepositedEvent;
import co.istad.account.domain.event.MoneyWithdrawnEvent;
import co.istad.account.domain.validate.AccountValidate;
import co.istad.common.domain.event.AccountCreatedEvent;
import co.istad.common.domain.exception.AccountDomainException;
import co.istad.common.domain.valueobject.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Currency;

@Slf4j
@NoArgsConstructor
@Getter
@EqualsAndHashCode
@Aggregate
public class AccountAggregate {

    @AggregateIdentifier
    private AccountId accountId;

    private String accountName;
    private String accountNumber;
    private String accountHolder;
    private CustomerId customerId;
    private AccountTypeCode accountTypeCode;
    private BranchId branchId;
    private Money balance;
    private AccountStatus accountStatus;
    ZonedDateTime createdAt;
    String createdBy;
    ZonedDateTime updatedAt;
    String updatedBy;

    private void validateAccountType(AccountTypeCode accountTypeCode) {
        if(accountTypeCode != AccountTypeCode.SAVING){
            throw new AccountDomainException("Account type can be only SAVING");
        }
    }

    private void validateInitialBalance(Money initialBalance) {
        Money minInitialBalance = new Money(BigDecimal.valueOf(10), Currency.getInstance("USD"));
        if(initialBalance.isLessThan(minInitialBalance)){
            throw new AccountDomainException("Initial balance can't be less than minimum initial balance. Create a new account is required 10$");
        };
    }

    private void checkAccountFreeze(AccountStatus accountStatus) {
        if(accountStatus == AccountStatus.FREEZE){
            throw new AccountDomainException("Account status is FREEZE");
        }
    }

//    private void transactionWhenAccountFreeze(AccountStatus accountStatus) {
//        checkAccountFreeze(accountStatus);
//
//    }

    @CommandHandler
    public AccountAggregate(CreateAccountCommand createAccountCommand) {

        //Perform domain logic

        //validate account number
        AccountValidate.validateAccountNumber(createAccountCommand.accountName());

        //validate account type code
        validateAccountType(createAccountCommand.accountTypeCode());

        //validate balance
        validateInitialBalance(createAccountCommand.initialBalance());



        //Publish event
        AccountCreatedEvent accountCreatedEvent = AccountCreatedEvent.builder()
                .accountId(createAccountCommand.accountId())
                .accountNumber(createAccountCommand.accountName())
                .accountHolder(createAccountCommand.accountHolder())
                .customerId(createAccountCommand.customerId())
                .accountTypeCode(createAccountCommand.accountTypeCode())
                .branchId(createAccountCommand.branchId())
                .initialBalance(createAccountCommand.initialBalance())
                .accountStatus(AccountStatus.ACTIVE)
                .createdAt(ZonedDateTime.now())
                .createdBy("ADMIN")
                .build();


        AggregateLifecycle.apply(accountCreatedEvent);
    }

    @CommandHandler
    public void handle(FreezeAccountCommand freezeAccountCommand){

        log.info("Aggregate Freezing account  {}", accountId);
        log.info("AccountStatus: {}", accountStatus);

        if(AccountStatus.FREEZE.equals(accountStatus)){
            throw new IllegalStateException("Account already frozen: " + accountId);
        }

        AccountFrozenEvent accountFrozenEvent = AccountFrozenEvent.builder()
                .accountId(freezeAccountCommand.accountId())
                .customerId(this.customerId)
                .previousStatus(accountStatus)
                .newStates(AccountStatus.FREEZE)
                .reason(freezeAccountCommand.remark())
                .requestedBy(freezeAccountCommand.requestedBy())
                .updatedAt(ZonedDateTime.now())
                .build();

        log.info("Freezing account Event {}", accountFrozenEvent);

        AggregateLifecycle.apply(accountFrozenEvent);
    }

    @CommandHandler
    public void handle(DepositMoneyCommand depositMoneyCommand){
        log.info("Aggregate DepositMoneyCommand: {}", depositMoneyCommand);
        if (!balance.currency().equals(depositMoneyCommand.amount().currency())){
            throw new IllegalArgumentException("The deposit amount must be the same as the current deposit amount");
        }

        //validate account freeze
        log.info("account status: {}", accountStatus);
        checkAccountFreeze(accountStatus);

        Money newBalance = new Money(
                balance.amount().add(depositMoneyCommand.amount().amount()), balance.currency()
        );

        MoneyDepositedEvent moneyDepositedEvent = MoneyDepositedEvent.builder()
                .accountId(depositMoneyCommand.accountId())
                .transactionId(depositMoneyCommand.transactionId())
                .customerId(this.customerId)
                .amount(depositMoneyCommand.amount())
                .newBalance(newBalance)
                .remark(depositMoneyCommand.remark())
                .createdAt(ZonedDateTime.now())
                .build();

        AggregateLifecycle.apply(moneyDepositedEvent);
    }


    @CommandHandler
    public void handle(WithdrawMoneyCommand withdrawMoneyCommand){

        log.info("Aggregate Withdraw: {}", withdrawMoneyCommand);

        if (!balance.currency().equals(withdrawMoneyCommand.amount().currency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }

        //validate account freeze
        log.info("account status: {}", accountStatus);
        checkAccountFreeze(accountStatus);

        // Check if balance is enough
        if (balance.amount().compareTo(withdrawMoneyCommand.amount().amount()) < 0) {
            throw new AccountDomainException("Insufficient balance");
        }

        Money newBalance = new Money(
                balance.amount().subtract(withdrawMoneyCommand.amount().amount()),
                balance.currency()
        );

        MoneyDepositedEvent moneyDepositedEvent = MoneyDepositedEvent.builder()
                .accountId(withdrawMoneyCommand.accountId())
                .transactionId(withdrawMoneyCommand.transactionId())
                .customerId(this.customerId)
                .amount(withdrawMoneyCommand.amount())
                .newBalance(newBalance)
                .remark(withdrawMoneyCommand.remark())
                .createdAt(ZonedDateTime.now())
                .build();

        AggregateLifecycle.apply(moneyDepositedEvent);
    }



    @EventSourcingHandler
    public void on(AccountCreatedEvent accountCreatedEvent) {
        this.accountId = accountCreatedEvent.accountId();
        this.accountNumber = accountCreatedEvent.accountNumber();
        this.accountHolder = accountCreatedEvent.accountHolder();
        this.customerId = accountCreatedEvent.customerId();
        this.accountTypeCode = accountCreatedEvent.accountTypeCode();
        this.branchId = accountCreatedEvent.branchId();
        this.balance = accountCreatedEvent.initialBalance();
        this.accountStatus = accountCreatedEvent.accountStatus();
        this.createdAt = accountCreatedEvent.createdAt();
        this.createdBy = accountCreatedEvent.createdBy();
    }

    @EventSourcingHandler
    public void on(AccountFrozenEvent accountFrozenEvent) {
//        this.accountId = accountFrozenEvent.accountId();
        this.accountStatus = AccountStatus.FREEZE;
    }

    @EventSourcingHandler
    public void on(MoneyDepositedEvent moneyDepositedEvent) {
        this.accountId = moneyDepositedEvent.accountId();
        this.balance = moneyDepositedEvent.newBalance();
    }

    @EventSourcingHandler
    public void on(MoneyWithdrawnEvent moneyWithdrawnEvent) {
        this.accountId = moneyWithdrawnEvent.accountId();
        this.balance = moneyWithdrawnEvent.newBalance();
    }

}
