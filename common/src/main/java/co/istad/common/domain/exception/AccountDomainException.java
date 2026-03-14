package co.istad.common.domain.exception;

public class AccountDomainException extends DomainException {
    public AccountDomainException(String message) {
        super(message);
    }

    public AccountDomainException(String message, Throwable throwable){
        super(message, throwable);
    }
}
