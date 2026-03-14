package co.istad.account.dataaccess.repository;

import co.istad.account.dataaccess.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerRepository  extends JpaRepository<CustomerEntity, UUID> {
}
