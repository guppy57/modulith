package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.AccountTypeEnum;
import com.guppy57.modulith.savings.ForbiddenException;
import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.EntryGroupedByDayView;
import com.guppy57.modulith.savings.views.AccountView;
import com.guppy57.modulith.savings.views.EntryView;
import com.guppy57.modulith.users.views.SavingsPreferencesView;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.parameters.P;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController()
@RequestMapping("/savings")
class SavingsController {

	private final SavingsApi api;

	record AccountRequest(String name, AccountTypeEnum type, double currentValue) {}

	record EntryRequest(double amount, Optional<LocalDate> entryDate) {}

	record PreferencesRequest(double monthlyGoal, double totalGoal) {}

	SavingsController(SavingsApi api) {
		this.api = api;
	}

	@GetMapping("/status")
	String status() {
		return api.status();
	}

	@GetMapping("/accounts")
	List<AccountView> getAccounts(@AuthenticationPrincipal Jwt jwt) {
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

	@PostMapping("/account")
	ResponseEntity<AccountView> createAccount(@RequestBody AccountRequest req, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));
		AccountView saved = api.createAccount(req.name, req.type, req.currentValue, userId);
		return ResponseEntity.ok(saved);
	}

	@DeleteMapping("/account/{id}")
	ResponseEntity<String> deleteAccount(@PathVariable long id, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));

		try {
			api.deleteAccount(id, userId);
			return ResponseEntity.ok().build();
		} catch (NoSuchElementException e) {
			return ResponseEntity.notFound().build();
		} catch (ForbiddenException e) {
			return ResponseEntity.status(403).build();
		}
	}

	@PutMapping("/account/{id}")
	ResponseEntity<AccountView> updateAccount(@RequestBody AccountRequest request, @PathVariable long id, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));

		try {
			AccountView view = api.updateAccount(request.name(), request.type(), request.currentValue(), id, userId);
			return ResponseEntity.ok(view);
		} catch (NoSuchElementException e) {
			return ResponseEntity.notFound().build();
		} catch (ForbiddenException e) {
			return ResponseEntity.status(403).build();
		}
	}

	@PostMapping("/account/{accountId}/entry")
	ResponseEntity<EntryView> createEntry(@RequestBody EntryRequest req, @PathVariable long accountId, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));

		try {
			LocalDate entryDate = req.entryDate.orElse(LocalDate.now());
			EntryView view = api.createEntry(accountId, entryDate, req.amount, userId);
			return ResponseEntity.ok(view);
		} catch (NoSuchElementException e) {
			return ResponseEntity.notFound().build();
		} catch (ForbiddenException e) {
			return ResponseEntity.status(403).build();
		}
	}

	@DeleteMapping("/entry/{id}")
	ResponseEntity<String> deleteEntry(@PathVariable long id, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));

		try {
			api.deleteEntry(id, userId);
			return ResponseEntity.ok("Entry deleted");
		} catch (NoSuchElementException e) {
			return ResponseEntity.notFound().build();
		} catch (ForbiddenException e) {
			return ResponseEntity.status(403).build();
		}
	}

	@PutMapping("/entry/{id}")
	ResponseEntity<EntryView> updateEntry(@PathVariable long id, @RequestBody EntryRequest request, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));

		try {
			EntryView updated = api.updateEntry(id, request.amount, userId);
			return ResponseEntity.ok(updated);
		} catch (NoSuchElementException e) {
			return ResponseEntity.notFound().build();
		} catch (ForbiddenException e) {
			return ResponseEntity.status(403).build();
		}
	}

	@PutMapping("/preferences")
	ResponseEntity<SavingsPreferencesView> updatePreferences(@RequestBody PreferencesRequest req, @AuthenticationPrincipal Jwt jwt) {
		UUID userId = UUID.fromString(Objects.requireNonNull(jwt.getSubject(), "JWT missing sub claim"));
		try {
			SavingsPreferencesView updated = api.updatePreferencesForUser(userId, req.monthlyGoal, req.totalGoal);
			return ResponseEntity.ok(updated);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
}
