package co.istad.account.infrastructure.client.dto;

import java.util.UUID;

public record CustomerResponse(
        UUID customerId,
        String name,
        String phoneNumber
) {
}