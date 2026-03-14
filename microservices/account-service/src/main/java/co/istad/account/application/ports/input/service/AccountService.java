package co.istad.account.application.ports.input.service;

import co.istad.account.application.dto.create.CreateAccountRequest;
import co.istad.account.application.dto.create.CreateAccountResponse;
import co.istad.account.application.dto.transaction.FreezeAccountRequest;
import co.istad.account.application.dto.transaction.FreezeResponse;
import co.istad.account.application.dto.transaction.TransactionRequest;
import co.istad.account.application.dto.transaction.TransactionResponse;

public interface AccountService {
    CreateAccountResponse createAccount(CreateAccountRequest request);
    TransactionResponse depositMoney( TransactionRequest request);
    TransactionResponse withdrawMoney(TransactionRequest request);
    FreezeResponse freezeAccount(FreezeAccountRequest request);
}
