package co.istad.account.dataaccess.entity;

import co.istad.common.domain.valueobject.AccountTypeCode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name="account_types")
@Getter
@Setter
@NoArgsConstructor
public class AccountTypeEntity {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    private AccountTypeCode accountTypeCode;

    @OneToMany(mappedBy = "accountType", cascade = CascadeType.ALL)
    private List<AccountEntity> accounts;

}
