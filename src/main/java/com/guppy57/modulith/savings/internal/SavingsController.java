package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class SavingsController {

	private final SavingsApi api;

	SavingsController(SavingsApi api) {
		this.api = api;
	}

	@GetMapping("/savings")
	String status() {
		return api.status();
	}

}
