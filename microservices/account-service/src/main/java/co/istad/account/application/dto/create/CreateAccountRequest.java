package co.istad.account.application.dto.create;

import co.istad.common.domain.valueobject.*;
import lombok.Builder;

@Builder
public record CreateAccountRequest (
        String accountName,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        Money initialBalance,
        AccountStatus accountStatus
){
}
