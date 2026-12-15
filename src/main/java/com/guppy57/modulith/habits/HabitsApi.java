package com.guppy57.modulith.habits;

/**
 * Public API of the habits module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface HabitsApi {

	String status();

}
