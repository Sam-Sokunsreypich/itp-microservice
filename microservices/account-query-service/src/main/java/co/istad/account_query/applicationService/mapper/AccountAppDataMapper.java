package co.istad.account_query.applicationService.mapper;

import co.istad.account_query.applicationService.AccountQueryServiceImpl;
import co.istad.account_query.applicationService.dto.AccountQueryResponse;
import co.istad.account_query.applicationService.ports.output.repository.AccountQueryRepository;
import co.istad.account_query.domain.entity.Account;
import co.istad.common.domain.event.AccountCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountAppDataMapper {
    AccountQueryResponse accountToAccountQueryResponse(Account account);

//    @Mapping(target = "customerId", source = "customerId.value")
//    @Mapping(target = "branchId", source = "branchId.value")
//    Account accountCreatedEventToAccount (AccountCreatedEvent accountCreatedEvent);

    @Mapping(target = "accountId", source = "accountId.value")   // ← unwrap AccountId
    @Mapping(target = "customerId", source = "customerId.value")
    @Mapping(target = "branchId", source = "branchId.value")
    @Mapping(target = "money", source = "initialBalance")
    @Mapping(target = "status", source = "accountStatus")
    Account accountCreatedEventToAccount(AccountCreatedEvent accountCreatedEvent);

}
