package com.guppy57.modulith.users;

import com.guppy57.modulith.users.views.SavingsPreferencesView;

import java.util.UUID;

/**
 * Public API of the users module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface UsersApi {

	String status();

	SavingsPreferencesView getSavingsPreferencesForUser(UUID userId);

	SavingsPreferencesView updateSavingsPreferencesForUser(UUID userId, double monthlyGoal, double totalGoal);

}
