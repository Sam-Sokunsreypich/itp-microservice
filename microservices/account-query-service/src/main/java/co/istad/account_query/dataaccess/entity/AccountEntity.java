package co.istad.account_query.dataaccess.entity;

//import co.istad.account.data.entity.AccountTypeEntity;
//import co.istad.account.domain.valueobject.AccountStatus;
//import co.istad.account.domain.valueobject.Money;
import co.istad.common.domain.valueobject.AccountStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.annotation.Version;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

////@Entity
//@Table(name="accounts")
//@Getter
//@Setter
//@NoArgsConstructor
//public class AccountEntity {
//
//    @Id
//    private UUID accountId;
//    private String accountNumber;
//    private String accountHolder;
//
//    private UUID customerId;
//    private UUID branchId;
//
////    @Embedded(onEmpty = Embedded.OnEmpty.USE_EMPTY)
////    private Money balance;
//
//    private BigDecimal balance;
//    private Currency currency;
//    private AccountStatus status;
//
////    @ManyToOne
////    @JoinColumn(name="account_type_id")
//    private UUID accountTypeId;
//
////    @Enumerated(EnumType.STRING)
//    private AccountTypeCode accountStatus;
//
//    private ZonedDateTime createdAt;
//    private ZonedDateTime updatedAt;
//    private String createdBy;
//    private String updatedBy;
//}
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
public class AccountEntity implements Persistable<UUID> {

    @Id
    private UUID accountId;
    private UUID customerId;
    private UUID branchId;
    private UUID accountTypeId;

    private String accountNumber;
    private String accountHolder;        // ← was accountHolderName, now matches DB

    private BigDecimal balance;
    private String currency;

    @Column("account_status")            // ← DB column is account_status, not status
    private AccountStatus accountStatus;

    private ZonedDateTime createdAt;
    private String createdBy;
    private ZonedDateTime updatedAt;
    private String updatedBy;

    @Version
    private Long version;

    @Transient
    private boolean newEntity = true;

    @Override
    public UUID getId() { return accountId; }

    @Override
    public boolean isNew() { return newEntity; }

    public AccountEntity markPersisted() {
        this.newEntity = false;
        return this;
    }
}