package com.guppy57.modulith.users.internal;

import com.guppy57.modulith.users.UsersApi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class UsersController {

	private final UsersApi api;

	UsersController(UsersApi api) {
		this.api = api;
	}

	@GetMapping("/users")
	String status() {
		return api.status();
	}

}
