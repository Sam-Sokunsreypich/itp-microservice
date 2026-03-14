package co.istad.account.application.dto.transaction;

import co.istad.common.domain.valueobject.AccountId;
import lombok.Builder;

@Builder
public record FreezeAccountRequest(
        AccountId accountId,
        String remark,
        String requestedBy
) {
}
