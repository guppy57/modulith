package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import com.guppy57.modulith.savings.views.SavingsAccountView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
	List<SavingsAccountView> getAccounts() {
		return api.getAccounts();
	}

	// get entries grouped by entry_date for the ledger view (need a new View)

	// get entries grouped by entry_date, but present with a "total" for that date for the dashboard view (could use same View as above with "daily_total" null?)

	// get user specific preferences using user service to get monthly goal and total goal (need View)
}
