package com.guppy57.modulith.savings;

import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.AccountView;
import com.guppy57.modulith.savings.views.EntryView;
import com.guppy57.modulith.savings.views.SummaryView;
import com.guppy57.modulith.users.views.SavingsPreferencesView;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Public API of the savings module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface SavingsApi {

	String status();

	List<AccountView> getAccounts(UUID userId);

	List<EntryGroupedByDayView> getEntriesGroupedByDay(UUID userId);

	SavingsPreferencesView getPreferencesForUser(UUID userId);

	AccountView createAccount(String name, AccountTypeEnum type, double currentValue, UUID userId);

	void deleteAccount(long accountId, UUID userId);

	AccountView updateAccount(String name, AccountTypeEnum type, double currentValue, long accountId, UUID userId);

	EntryView createEntry(long accountId, LocalDate entryDate, double amount, UUID userId);

	void deleteEntry(long entryId, UUID userId);

	EntryView updateEntry(long entryId, double amount, UUID userId);

	SavingsPreferencesView updatePreferencesForUser(UUID userId, double monthlyGoal, double totalGoal);

	SummaryView getSummaryForUser(UUID userId);
}
