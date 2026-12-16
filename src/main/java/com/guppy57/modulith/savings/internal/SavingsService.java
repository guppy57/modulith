package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.AccountTypeEnum;
import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.EntryView;
import com.guppy57.modulith.savings.views.AccountView;
import com.guppy57.modulith.users.UsersApi;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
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
	public List<AccountView> getAccounts(UUID userId) {
		return accountRepo.findAll().stream()
			.map(this::mapSavingsAccountToView)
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

	@Override
	public AccountView createAccount(String name, AccountTypeEnum type, double currentValue, UUID userId) {
		SavingsAccount account = new SavingsAccount(0, userId, name, type, currentValue, Instant.now());
		SavingsAccount saved = accountRepo.save(account);
		return mapSavingsAccountToView(saved);
	}

	@Override
	public boolean deleteAccount(long accountId, UUID userId) {
		if (accountRepo.findById(accountId).get().getUserId().equals(userId)) {
			accountRepo.deleteById(accountId);
			return true;
		}

		return false;
	}

	@Override
	public AccountView updateAccount(String name, AccountTypeEnum type, double currentValue, long accountId, UUID userId) {
		SavingsAccount account = accountRepo.findById(accountId).orElseThrow();

		if (userId.equals(account.getUserId())) {
			SavingsAccount update = new SavingsAccount(accountId, userId, name, type, currentValue, account.getCreatedAt());
			SavingsAccount saved = accountRepo.save(update);
			return mapSavingsAccountToView(saved);
		}

		return null;
	}

	@Override
	public EntryView createEntry(long accountId, LocalDate entryDate, double amount, UUID userId) {
		SavingsAccount account = accountRepo.findById(accountId).orElseThrow();

		if (userId.equals(account.getUserId())) {
			SavingsEntry entry = new SavingsEntry(0, accountId, entryDate, Instant.now(), amount);
			SavingsEntry saved = entryRepo.save(entry);
			return mapSavingsEntryToView(saved);
		}

		return null;
	}

	@Override
	public boolean deleteEntry(long entryId, UUID userId) {
		if (!accountRepo.findByEntryId(entryId).get().getUserId().equals(userId)) return false;

		// delete an entry (just sets it to the last non-zero value for the account)
	}

	private AccountView mapSavingsAccountToView(SavingsAccount s) {
		return new AccountView(s.getId(), s.getUserId(), s.getName(), s.getType().name(), s.getCurrentValue());
	}

	private EntryView mapSavingsEntryToView(SavingsEntry e) {
		return new EntryView(e.getId(), e.getAccountId(), e.getAmount());
	}

}
