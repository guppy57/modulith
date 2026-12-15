package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.SavingsAccountView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class SavingsService implements SavingsApi {

	private final SavingsAccountRepo accountRepo;

	SavingsService(SavingsAccountRepo accountRepo) {
		this.accountRepo = accountRepo;
	}

	@Override
	public String status() {
		return "savings module is up";
	}

	@Override
	public List<SavingsAccountView> getAccounts() {
		return accountRepo.findAll().stream()
			.map(account -> new SavingsAccountView(
				account.getId(),
				account.getUserId(),
				account.getName(),
				account.getType().name(),
				account.getCurrentValue()))
			.toList();
	}

}
