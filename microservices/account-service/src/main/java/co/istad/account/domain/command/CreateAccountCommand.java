package co.istad.account.domain.command;

import co.istad.common.domain.valueobject.*;
import lombok.Builder;

@Builder
public record CreateAccountCommand(
        AccountId accountId,
        String accountName,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        Money initialBalance,
        AccountStatus accountStatus
) {
}
