package co.istad.account.infrastructure.client.dto;

import java.util.UUID;

public record CustomerExternalResponse(
        UUID customerId,
        NameResponse name,
        String phoneNumber
) {}
