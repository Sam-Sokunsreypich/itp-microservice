package co.istad.account.dataaccess.entity;

import co.istad.common.domain.valueobject.AccountStatus;
//import co.istad.account.domain.valueobject.Money;
import co.istad.common.domain.valueobject.Money;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name="accounts")
@Getter
@Setter
@NoArgsConstructor
public class AccountEntity {

    @Id
    private UUID accountId;
    private String accountNumber;
    private String accountHolder;

    private UUID customerId;
    private UUID branchId;

    @Embedded
    private Money balance;

    @ManyToOne
    @JoinColumn(name="account_type_id")
    private AccountTypeEntity accountType;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private String createdBy;
    private String updatedBy;


}
