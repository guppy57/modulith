package com.guppy57.modulith.savings.internal;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SavingsAccountRepo extends ListCrudRepository<SavingsAccount, Long> {

    @Query("""
        SELECT sa.* FROM savings_accounts sa
        JOIN savings_entries se ON sa.id = se.account_id
        WHERE se.id = :entryId
        """)
    Optional<SavingsAccount> findByEntryId(long entryId);

    List<SavingsAccount> findByUserId(UUID userId);

}
