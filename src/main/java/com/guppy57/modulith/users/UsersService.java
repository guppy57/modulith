package com.guppy57.modulith.users;

import org.springframework.stereotype.Service;

@Service
class UsersService implements UsersApi {

	@Override
	public String status() {
		return "users module is up";
	}

}
