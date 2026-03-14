package co.istad.account_query.applicationService;

import co.istad.account_query.applicationService.dto.AccountQueryResponse;
import co.istad.account_query.applicationService.mapper.AccountAppDataMapper;
import co.istad.account_query.applicationService.ports.input.service.AccountQueryService;
import co.istad.account_query.applicationService.ports.output.repository.AccountQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountQueryServiceImpl implements AccountQueryService {

    private final AccountQueryRepository accountQueryRepository;
    private final AccountAppDataMapper accountAppDataMapper;

    @Override
    public Mono<AccountQueryResponse> getByAccountId(UUID accountId) {
        return accountQueryRepository
                .findById(accountId)
                .map(accountAppDataMapper::accountToAccountQueryResponse);
    }
}
