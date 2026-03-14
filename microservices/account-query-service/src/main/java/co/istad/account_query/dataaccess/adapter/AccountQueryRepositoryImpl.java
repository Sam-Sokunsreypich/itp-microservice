package co.istad.account_query.dataaccess.adapter;

import co.istad.account_query.applicationService.ports.output.repository.AccountQueryRepository;
import co.istad.account_query.dataaccess.entity.AccountEntity;
import co.istad.account_query.dataaccess.mapper.AccountDataAccessMapper;
import co.istad.account_query.dataaccess.repository.AccountQueryReactiveRepository;
import co.istad.account_query.domain.entity.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class AccountQueryRepositoryImpl implements AccountQueryRepository {

    private final AccountQueryReactiveRepository accountQueryReactiveRepository;
    private final AccountDataAccessMapper accountDataAccessMapper;

    @Override
    public Mono<Account> save(Account account) {

        AccountEntity accountEntity = accountDataAccessMapper.accountToAccountEntity(account);


        return accountQueryReactiveRepository
                .save(accountEntity)
                .map(AccountEntity::markPersisted)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }

    @Override
    public Mono<Account> findById(UUID id) {
        return accountQueryReactiveRepository.findById(id)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }
}
