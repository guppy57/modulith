package com.guppy57.modulith;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

	private final ApplicationModules modules = ApplicationModules.of(ModulithApplication.class);

	@Test
	void verifiesModuleStructure() {
		modules.forEach(System.out::println);
		modules.verify();
	}

}
