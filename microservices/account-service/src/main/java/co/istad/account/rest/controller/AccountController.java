package co.istad.account.rest.controller;

import co.istad.account.application.ports.input.service.AccountService;
import co.istad.account.application.dto.create.CreateAccountRequest;
import co.istad.account.application.dto.create.CreateAccountResponse;
import co.istad.account.application.dto.transaction.FreezeAccountRequest;
import co.istad.account.application.dto.transaction.FreezeResponse;
import co.istad.account.application.dto.transaction.TransactionRequest;
import co.istad.account.application.dto.transaction.TransactionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@Slf4j
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public CreateAccountResponse createAccount(@RequestBody CreateAccountRequest createAccountRequest) {
        log.info("create account");
        return accountService.createAccount(createAccountRequest);
    }

    @PatchMapping("/deposit")
    public TransactionResponse deposit(
//            @PathVariable UUID accountId,
            @RequestBody TransactionRequest transactionRequest) {
        log.info("deposit");
        return accountService.depositMoney(transactionRequest);
    }

    @PatchMapping("/withdraw")
    public TransactionResponse withdraw(
//            @PathVariable UUID accountId,
            @RequestBody TransactionRequest transactionRequest) {
        log.info("withdraw");
        return accountService.withdrawMoney(transactionRequest);
    }

    @PatchMapping("/freeze")
    public FreezeResponse freeze(@RequestBody FreezeAccountRequest freezeAccountRequest) {
        log.info("freeze");
        return accountService.freezeAccount(freezeAccountRequest);
    }
}
