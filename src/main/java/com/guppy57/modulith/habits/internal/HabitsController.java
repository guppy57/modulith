package com.guppy57.modulith.habits.internal;

import com.guppy57.modulith.habits.HabitsApi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HabitsController {

	private final HabitsApi api;

	HabitsController(HabitsApi api) {
		this.api = api;
	}

	@GetMapping("/habits")
	String status() {
		return api.status();
	}

}
