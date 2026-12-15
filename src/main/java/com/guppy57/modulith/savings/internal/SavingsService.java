package com.guppy57.modulith.savings.internal;

import com.guppy57.modulith.savings.SavingsApi;
import org.springframework.stereotype.Service;

@Service
class SavingsService implements SavingsApi {

	@Override
	public String status() {
		return "savings module is up";
	}

}
