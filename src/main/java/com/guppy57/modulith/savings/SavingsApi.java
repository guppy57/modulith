package com.guppy57.modulith.savings;

import com.guppy57.modulith.savings.views.SavingsAccountView;

import java.util.List;

/**
 * Public API of the savings module. Other modules may only depend on this package;
 * everything under {@code internal} is hidden from them.
 */
public interface SavingsApi {

	String status();

	List<SavingsAccountView> getAccounts();

}
