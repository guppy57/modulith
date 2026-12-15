package com.guppy57.modulith.users;

import com.guppy57.modulith.users.internal.UsersRepo;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
class UsersService implements UsersApi {

	private final UsersRepo usersRepo;

	UsersService(UsersRepo usersRepo) {
		this.usersRepo = usersRepo;
	}

	@Override
	public String status() {
		return "users module is up";
	}

	@Override
	public SavingsPreferencesView getSavingsPreferencesForUser(UUID userId) {
		return usersRepo.findById(userId)
				.map(user -> new SavingsPreferencesView(user.getSavingsGoal(), user.getSavingsMonthlyGoal()))
				.orElseThrow(() -> new RuntimeException("no user with id: " + userId));
	}

}
