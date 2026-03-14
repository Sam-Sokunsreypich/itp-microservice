package co.istad.account.application.dto.transaction;

import co.istad.common.domain.valueobject.AccountId;
import co.istad.common.domain.valueobject.Money;
import lombok.Builder;

@Builder
public record TransactionRequest(
        AccountId accountId,
        Money amount,
        String remark
) {
}
