package com.guppy57.modulith.users;

/**
 * Public API of the users module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface UsersApi {

	String status();

}
