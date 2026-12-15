package com.guppy57.modulith.savings.views;

import java.time.Instant;

public record SavingsAccountView(long id, long userId, String name, String type, double currentValue) {
}
