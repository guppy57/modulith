package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.SavingsAccountView;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController()
@RequestMapping("/savings")
class SavingsController {

	private final SavingsApi api;

	SavingsController(SavingsApi api) {
		this.api = api;
	}

	@GetMapping("/status")
	String status() {
		return api.status();
	}

	@GetMapping("/accounts")
	List<SavingsAccountView> getAccounts(@AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));
		return api.getAccounts(userId);
	}

	@GetMapping("/entries")
	List<EntryGroupedByDayView> getEntries(@AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));
		return api.getEntriesGroupedByDay(userId);
	}

	@GetMapping("/preferences")
	SavingsPreferencesView getPreferences(@AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));
		return api.getPreferencesForUser(userId);
	}

	// get a summary view: entries + all stats and calculations in one call
	// totalSaved
	// totalSaved / totalGoal
	// totalSavedThisMonth
	// totalSavedThisYear
	// totalLeftToSave
	// accountTotal / totalGoal (shows which accounts are what percent of the goal)
	// averageSavedPerMonth
	// projectedEndMonthPerMonthlyGoal (uses the user's stated monthly contributions)
	// projectedEndMonthPerAverageSaved (uses actual average saved)

	// certain things need to probably be calculated on the frontend so that when the user changes
	// their monthly contribution goal with a slider they can quickly so how their downstream values change

	// -- CLAUDE START HERE --
	// create a new account
	// delete an account
	// edit an account

	// create a new entry (needs to update current_value of the account in question
	// delete an entry (just sets it to 0)
	// edit an entry

	// edit savings preferences

}
