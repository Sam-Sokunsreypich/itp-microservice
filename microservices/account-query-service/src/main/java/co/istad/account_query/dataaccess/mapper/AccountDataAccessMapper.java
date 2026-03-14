package co.istad.account_query.dataaccess.mapper;

import co.istad.account_query.dataaccess.entity.AccountEntity;
import co.istad.account_query.domain.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountDataAccessMapper {

    @Mapping(target = "accountHolder", source = "accountHolder")
    @Mapping(target = "accountStatus", source = "status")    // ← domain.status → entity.accountStatus
    @Mapping(target = "balance", source = "money.amount")
    @Mapping(target = "currency", source = "money.currency")
    AccountEntity accountToAccountEntity(Account account);

    @Mapping(target = "status", source = "accountStatus")    // ← reverse
    @Mapping(target = "money.amount", source = "balance")
    @Mapping(target = "money.currency", source = "currency")
    Account accountEntityToAccount(AccountEntity accountEntity);

}
