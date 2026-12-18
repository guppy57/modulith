package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.AccountTypeEnum;
import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.*;
import com.guppy57.modulith.savings.ForbiddenException;
import com.guppy57.modulith.users.UsersApi;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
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
		return accountRepo.findByUserId(userId).stream()
			.map(this::mapSavingsAccountToView)
			.toList();
	}

	@Override
	public List<EntryGroupedByDayView> getEntriesGroupedByDay(UUID userId) {
		return entryRepo.findByUserId(userId).stream()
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
	public void deleteAccount(long accountId, UUID userId) {
		SavingsAccount account = accountRepo.findById(accountId).orElseThrow();

		if (!account.getUserId().equals(userId)) {
			throw new ForbiddenException();
		}

		accountRepo.deleteById(accountId);
	}

	@Override
	public AccountView updateAccount(String name, AccountTypeEnum type, double currentValue, long accountId, UUID userId) {
		SavingsAccount account = accountRepo.findById(accountId).orElseThrow();

		if (!userId.equals(account.getUserId())) {
			throw new ForbiddenException();
		}

		SavingsAccount update = new SavingsAccount(accountId, userId, name, type, currentValue, account.getCreatedAt());
		SavingsAccount saved = accountRepo.save(update);
		return mapSavingsAccountToView(saved);
	}

	@Override
	public EntryView createEntry(long accountId, LocalDate entryDate, double amount, UUID userId) {
		SavingsAccount account = accountRepo.findById(accountId).orElseThrow();

		if (!userId.equals(account.getUserId())) {
			throw new ForbiddenException();
		}

		SavingsEntry entry = new SavingsEntry(0, accountId, entryDate, Instant.now(), amount);
		SavingsEntry saved = entryRepo.save(entry);
		return mapSavingsEntryToView(saved);
	}

	@Override
	public void deleteEntry(long entryId, UUID userId) {
		if (!accountRepo.findByEntryId(entryId).orElseThrow().getUserId().equals(userId)) {
			throw new ForbiddenException();
		}

		entryRepo.deleteById(entryId);
	}

	@Override
	public EntryView updateEntry(long entryId, double amount, UUID userId) {
		if (!accountRepo.findByEntryId(entryId).orElseThrow().getUserId().equals(userId)) {
			throw new ForbiddenException();
		}

		SavingsEntry updated = changeEntryAmount(entryId, amount);
		return mapSavingsEntryToView(updated);
	}

	@Override
	public SavingsPreferencesView updatePreferencesForUser(UUID userId, double monthlyGoal, double totalGoal) {
		return this.usersApi.updateSavingsPreferencesForUser(userId, monthlyGoal, totalGoal);
	}

	@Override
	public SummaryView getSummaryForUser(UUID userId) {
		double totalSaved;
		LocalDate monthStart;
		LocalDate monthEnd;
		LocalDate yearStart;
		LocalDate yearEnd;
		HashMap<Integer, Double> monthlyTotals = new HashMap<>();
		HashMap<Integer, Double> yearlyTotals = new HashMap<>();
		HashMap<Long, AccountSummaryView> accountTotals = new HashMap<>();
		HashMap<Long, AccountTypeSummaryView> typeTotals = new HashMap<>();

		List<EntryGroupedByDayView> entries = this.getEntriesGroupedByDay(userId);

		for (int x = 0; x < entries.toArray().length; x++) {

		}

	}

	private SavingsEntry changeEntryAmount(long entryId, double amount) {
		SavingsEntry entry = entryRepo.findById(entryId).orElseThrow();
		entry.setAmount(amount);
		entryRepo.save(entry);
		return entry;
	}

	private AccountView mapSavingsAccountToView(SavingsAccount s) {
		return new AccountView(s.getId(), s.getUserId(), s.getName(), s.getType().name(), s.getCurrentValue());
	}

	private EntryView mapSavingsEntryToView(SavingsEntry e) {
		return new EntryView(e.getId(), e.getAccountId(), e.getAmount());
	}

}
