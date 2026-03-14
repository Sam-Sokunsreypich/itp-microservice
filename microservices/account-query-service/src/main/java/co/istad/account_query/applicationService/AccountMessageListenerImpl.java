package co.istad.account_query.applicationService;

import co.istad.account_query.applicationService.dto.AccountQueryResponse;
import co.istad.account_query.applicationService.mapper.AccountAppDataMapper;
import co.istad.account_query.applicationService.ports.input.message.listener.AccountMessageListener;
import co.istad.account_query.applicationService.ports.input.service.AccountQueryService;
import co.istad.account_query.applicationService.ports.output.repository.AccountQueryRepository;
import co.istad.account_query.domain.entity.Account;
import co.istad.common.domain.event.AccountCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountMessageListenerImpl implements AccountMessageListener {

    private final AccountQueryRepository accountQueryRepository;
    private final AccountAppDataMapper accountAppDataMapper;

    @Override
    public void onAccountCreatedEvent(AccountCreatedEvent accountCreatedEvent) {

        Account account = accountAppDataMapper.accountCreatedEventToAccount(accountCreatedEvent);

        log.info("Mapped Account {}", account);

        accountQueryRepository.save(account)
//                .doOnSuccess(data -> log.info("Saved account successfully {}", account))
                .subscribe(
//                        null,error-> log.error("Failed to save account {}",error.getMessage())
                );
    }
}
