package co.istad.account.application.dto.transaction;

import lombok.Builder;

import java.util.UUID;

@Builder
public record FreezeResponse(
        UUID accountId,
        String remark,
        String requestedBy
//        AccountStatus accountStatus
) {
}
