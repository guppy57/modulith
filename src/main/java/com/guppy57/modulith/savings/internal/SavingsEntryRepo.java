package com.guppy57.modulith.savings.internal;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;
import java.util.UUID;

public interface SavingsEntryRepo extends ListCrudRepository<SavingsEntry, Long> {

    @Query("""
        SELECT se.* FROM savings_entries se
        JOIN savings_accounts sa ON se.account_id = sa.id
        WHERE sa.user_id = :userId
        """)
    List<SavingsEntry> findByUserId(UUID userId);

}
