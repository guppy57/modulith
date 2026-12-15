package com.guppy57.modulith.habits.internal;

import com.guppy57.modulith.habits.HabitsApi;
import org.springframework.stereotype.Service;

@Service
class HabitsService implements HabitsApi {

	@Override
	public String status() {
		return "habits module is up";
	}

}
