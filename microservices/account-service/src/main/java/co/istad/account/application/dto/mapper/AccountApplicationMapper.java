package co.istad.account.application.dto.mapper;


import co.istad.account.application.dto.create.CreateAccountRequest;
import co.istad.account.application.dto.transaction.FreezeAccountRequest;
import co.istad.account.application.dto.transaction.TransactionRequest;
import co.istad.account.dataaccess.entity.AccountEntity;
import co.istad.account.domain.command.CreateAccountCommand;
import co.istad.account.domain.command.DepositMoneyCommand;
import co.istad.account.domain.command.FreezeAccountCommand;
import co.istad.account.domain.command.WithdrawMoneyCommand;
import co.istad.account.domain.valueobject.TransactionId;
import co.istad.common.domain.event.AccountCreatedEvent;
import co.istad.common.domain.valueobject.AccountId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper (componentModel="spring")
public interface AccountApplicationMapper {
//    CreateAccountResponse accountCreatedEventToCreateAccountResponse(AccountCreatedEvent accountCreatedEvent);

    FreezeAccountCommand freezeAccountRequestToFreezeAccountCommand(FreezeAccountRequest freezeAccountRequest);
    CreateAccountCommand createAccountRequestToCreateAccountCommand(AccountId accountId, CreateAccountRequest createAccountRequest);

    @Mapping(source = "accountId.value", target="accountId" )
    @Mapping(source = "customerId.value", target = "customerId")
    @Mapping(source = "branchId.value", target = "branchId")
    @Mapping(source = "initialBalance.amount", target = "balance.amount")
    @Mapping(source = "initialBalance.currency", target = "balance.currency")
    AccountEntity accountCreatedEventToAccountEntity(AccountCreatedEvent accountCreatedEvent);

    DepositMoneyCommand transactionRequestToDepositMoneyCommand(TransactionId transactionId, TransactionRequest transactionRequest);
    WithdrawMoneyCommand transactionRequestToWithdrawMoneyCommand(TransactionId transactionId, TransactionRequest transactionRequest);
}
