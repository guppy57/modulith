package com.guppy57.modulith.savings;

/**
 * Public API of the savings module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface SavingsApi {

	String status();

}
