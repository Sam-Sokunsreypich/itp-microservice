package co.istad.account.domain.validate;

import co.istad.common.domain.exception.AccountDomainException;

public class AccountValidate {

    public static void validateAccountNumber(String accountNumber) {
        if (accountNumber == null){
            throw new AccountDomainException("Account number connot be null");
        }
        if (!accountNumber.matches("^\\d{9}$")){
            throw new AccountDomainException("Account number is invalid");
        }
    }
}
