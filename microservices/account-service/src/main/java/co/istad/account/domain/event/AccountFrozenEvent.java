package co.istad.account.domain.event;

import co.istad.common.domain.valueobject.AccountStatus;
import co.istad.common.domain.valueobject.AccountId;
import co.istad.common.domain.valueobject.CustomerId;
import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record AccountFrozenEvent(
        AccountId accountId,
        CustomerId customerId,
        AccountStatus previousStatus,
        AccountStatus newStates,
        String reason,
        String requestedBy,
        ZonedDateTime updatedAt
) {
}
