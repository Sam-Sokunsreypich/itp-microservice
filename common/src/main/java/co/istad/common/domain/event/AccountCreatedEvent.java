package co.istad.common.domain.event;


import co.istad.common.domain.valueobject.*;
import lombok.Builder;

import java.time.ZonedDateTime;

@Builder
public record AccountCreatedEvent(
        AccountId accountId,
        String accountNumber,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        AccountStatus accountStatus,
        Money initialBalance,
        ZonedDateTime createdAt,
        String createdBy
) {
}
