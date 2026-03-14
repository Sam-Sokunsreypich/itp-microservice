package co.istad.account.domain.command;

import co.istad.account.domain.valueobject.TransactionId;
import co.istad.common.domain.valueobject.AccountId;
import co.istad.common.domain.valueobject.Money;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record WithdrawMoneyCommand(

        @TargetAggregateIdentifier
        AccountId accountId,

        TransactionId transactionId,
        Money amount,
        String remark

) {
}
