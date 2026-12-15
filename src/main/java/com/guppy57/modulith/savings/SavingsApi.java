package com.guppy57.modulith.savings;

import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.SavingsAccountView;
import com.guppy57.modulith.users.views.SavingsPreferencesView;

import java.util.List;
import java.util.UUID;

/**
 * Public API of the savings module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface SavingsApi {

	String status();

	List<SavingsAccountView> getAccounts(UUID userId);

	List<EntryGroupedByDayView> getEntriesGroupedByDay(UUID userId);

	SavingsPreferencesView getPreferencesForUser(UUID userId);

}
