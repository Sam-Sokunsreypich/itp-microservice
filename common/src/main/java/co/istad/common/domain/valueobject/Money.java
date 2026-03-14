package co.istad.common.domain.valueobject;

import co.istad.common.domain.exception.DomainException;

import java.math.BigDecimal;
import java.util.Currency;
//import java.util.Currency;

public record Money(
        BigDecimal amount,
        Currency currency
) {

    public boolean isLessThan( Money other) {
        checkSameCurrency(other.currency);
        return amount.compareTo(other.amount) < 0;
    }
    public boolean isGreaterThan(Money other){
        checkSameCurrency(other.currency);
        return amount.compareTo(other.amount) > 0;

    }
    public boolean isLessThanOrEqual( Money other) {
        checkSameCurrency(other.currency);
        return amount.compareTo(other.amount) <= 0;
    }
    public boolean isGreaterThanOrEqual(Money other){
        checkSameCurrency(other.currency);
        return amount.compareTo(other.amount) >= 0;

    }
    public void checkSameCurrency(Currency currency) {
        if (this.currency != currency){
            throw new DomainException("Currency does not match");
        }
    }
}

