package co.istad.account_query.applicationService.dto;

import java.util.UUID;

public record AccountQueryResponse(
        UUID accountId,
        String accountNo
) {
}
