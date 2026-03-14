package co.istad.account_query.rest;

import co.istad.account_query.applicationService.dto.AccountQueryResponse;
import co.istad.account_query.applicationService.ports.input.service.AccountQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountQueryController {

    private final AccountQueryService accountQueryService;

    @GetMapping
    Mono<AccountQueryResponse> getAccountById(@PathVariable UUID accountId){
        return accountQueryService.getByAccountId(accountId);
    }
}
