package co.istad.account_query.applicationService.ports.output.repository;

import co.istad.account_query.domain.entity.Account;
import reactor.core.publisher.Mono;

import java.util.UUID;

//Output port for data access technology
public interface AccountQueryRepository {

    //save account
    Mono<Account> save(Account account);
    Mono<Account> findById(UUID id);
}
