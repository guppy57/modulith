package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.EntryView;
import com.guppy57.modulith.savings.views.SavingsAccountView;
import com.guppy57.modulith.users.UsersApi;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
class SavingsService implements SavingsApi {

	private final SavingsAccountRepo accountRepo;
	private final SavingsEntryRepo entryRepo;
	private final UsersApi usersApi;

	SavingsService(SavingsAccountRepo accountRepo, SavingsEntryRepo entryRepo, UsersApi usersApi) {
		this.accountRepo = accountRepo;
		this.entryRepo = entryRepo;
		this.usersApi = usersApi;
	}

	@Override
	public String status() {
		return "savings module is up";
	}

	@Override
	public SavingsPreferencesView getPreferencesForUser(UUID userId) {
		return this.usersApi.getSavingsPreferencesForUser(userId);
	}

	@Override
	public List<SavingsAccountView> getAccounts(UUID userId) {
		return accountRepo.findAll().stream()
			.map(account -> new SavingsAccountView(
				account.getId(),
				account.getUserId(),
				account.getName(),
				account.getType().name(),
				account.getCurrentValue()))
			.toList();
	}

	@Override
	public List<EntryGroupedByDayView> getEntriesGroupedByDay(UUID userId) {
		return entryRepo.findAll().stream()
			.collect(Collectors.groupingBy(SavingsEntry::getEntryDate, TreeMap::new, Collectors.toList()))
			.entrySet().stream()
			.map(e -> new EntryGroupedByDayView(
				e.getKey(),
				e.getValue().stream().mapToDouble(SavingsEntry::getAmount).sum(),
				e.getValue().stream()
					.map(entry -> new EntryView(entry.getId(), entry.getAccountId(), entry.getAmount()))
					.toList()))
			.toList();
	}

}
