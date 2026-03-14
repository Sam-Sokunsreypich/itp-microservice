package co.istad.account_query.applicationService.ports.input.service;

import co.istad.account_query.applicationService.dto.AccountQueryResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

//Input port for app service
public interface AccountQueryService {
    Mono<AccountQueryResponse> getByAccountId(UUID accountId);
}
