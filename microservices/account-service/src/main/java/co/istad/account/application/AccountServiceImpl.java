package co.istad.account.application;

import co.istad.account.application.dto.create.CreateAccountRequest;
import co.istad.account.application.dto.create.CreateAccountResponse;
import co.istad.account.application.dto.mapper.AccountApplicationMapper;
import co.istad.account.application.dto.transaction.FreezeAccountRequest;
import co.istad.account.application.dto.transaction.FreezeResponse;
import co.istad.account.application.dto.transaction.TransactionRequest;
import co.istad.account.application.dto.transaction.TransactionResponse;
import co.istad.account.application.ports.input.service.AccountService;
import co.istad.account.domain.command.CreateAccountCommand;
import co.istad.account.domain.command.DepositMoneyCommand;
import co.istad.account.domain.command.FreezeAccountCommand;
import co.istad.account.domain.command.WithdrawMoneyCommand;
import co.istad.account.domain.valueobject.TransactionId;
import co.istad.account.application.ports.output.client.CustomerAcl;
import co.istad.account.infrastructure.client.dto.CustomerResponse;
import co.istad.common.domain.valueobject.AccountId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountApplicationMapper accountMapper;
    private final CommandGateway commandGateway;
    private final CustomerAcl customerAcl;

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest request) {
        //1. transfer from request to command
        CreateAccountCommand createAccountCommand = accountMapper.createAccountRequestToCreateAccountCommand(new AccountId(UUID.randomUUID()),request);
       log.info("CreateAccountCommand: {}", createAccountCommand);

        CustomerResponse customerResponse = customerAcl.getCustomer(createAccountCommand.customerId().getValue());
        log.info("Input customerId: {}",createAccountCommand.customerId().getValue());
        if (customerResponse == null) {
            throw new IllegalArgumentException("Customer does not exist");
        }
        //2. Invoke and handle Axon command gateway
        AccountId result =  commandGateway.sendAndWait(createAccountCommand);
        log.info("CommandGateway Result: {}", result);


        return CreateAccountResponse.builder()
                .accountId(createAccountCommand.accountId().value())
                .customerId(createAccountCommand.customerId().getValue())
                .build();
    }

    @Override
    public TransactionResponse depositMoney( TransactionRequest depositMoneyRequest) {

        TransactionId transactionId = new TransactionId(UUID.randomUUID());
        DepositMoneyCommand depositMoneyCommand = accountMapper.transactionRequestToDepositMoneyCommand( transactionId, depositMoneyRequest);
        log.info("DepositMoneyCommand: {}", depositMoneyCommand);

        TransactionId transactionId1 = commandGateway.sendAndWait(depositMoneyCommand);

        return TransactionResponse.builder()
                .accountId(depositMoneyCommand.accountId().value())
                .transactionId(depositMoneyCommand.transactionId().value())
                .amount(depositMoneyCommand.amount())
                .remark(depositMoneyCommand.remark())
                .build();
    }


    @Override
    public TransactionResponse withdrawMoney( TransactionRequest withdrawMoneyRequest) {
        TransactionId transactionId = new TransactionId(UUID.randomUUID());
        WithdrawMoneyCommand withdrawMoneyCommand = accountMapper.transactionRequestToWithdrawMoneyCommand(transactionId, withdrawMoneyRequest);
        log.info("WithdrawMoney: {}", withdrawMoneyCommand);

        TransactionId transactionId1 = commandGateway.sendAndWait(withdrawMoneyCommand);

        return TransactionResponse.builder()
                .accountId(withdrawMoneyCommand.accountId().value())
                .transactionId(withdrawMoneyCommand.transactionId().value())
                .amount(withdrawMoneyCommand.amount())
                .remark(withdrawMoneyCommand.remark())
                .build();
    }

    @Override
    public FreezeResponse freezeAccount(FreezeAccountRequest request) {

        log.info("FreezeAccount: {}", request);
        FreezeAccountCommand freezeAccountCommand = accountMapper.freezeAccountRequestToFreezeAccountCommand(request);

        commandGateway.sendAndWait(freezeAccountCommand);

        log.info("AccountId: {}", freezeAccountCommand.accountId().value());
        return FreezeResponse.builder()
                .accountId(freezeAccountCommand.accountId().value())
                .remark(freezeAccountCommand.remark())
                .requestedBy(freezeAccountCommand.requestedBy())
//                .accountStatus(freezeAccountCommand.)
                .build();
    }
}
