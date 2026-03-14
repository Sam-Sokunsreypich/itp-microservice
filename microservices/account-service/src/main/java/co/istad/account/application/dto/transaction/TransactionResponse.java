package co.istad.account.application.dto.transaction;

import co.istad.common.domain.valueobject.Money;
import lombok.Builder;

import java.util.UUID;

@Builder
public record TransactionResponse (
        UUID accountId,
        UUID transactionId,
        Money amount,
        String remark
){
}
