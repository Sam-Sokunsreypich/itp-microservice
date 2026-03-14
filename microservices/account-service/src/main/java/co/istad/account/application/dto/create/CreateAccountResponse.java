package co.istad.account.application.dto.create;

import lombok.Builder;

import java.util.UUID;

@Builder
public record CreateAccountResponse (
        UUID accountId,
        UUID customerId

){
}
