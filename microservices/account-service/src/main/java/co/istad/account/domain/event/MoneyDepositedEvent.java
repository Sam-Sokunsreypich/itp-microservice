package co.istad.account.domain.event;

import co.istad.account.domain.valueobject.TransactionId;
import co.istad.common.domain.valueobject.AccountId;
import co.istad.common.domain.valueobject.CustomerId;
import co.istad.common.domain.valueobject.Money;
import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record MoneyDepositedEvent(
        AccountId accountId,
        CustomerId customerId,
        TransactionId transactionId,
        Money amount,
        Money newBalance,
        String remark,
        ZonedDateTime createdAt
) {
}
