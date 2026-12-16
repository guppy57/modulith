package com.guppy57.modulith.savings.views;

import java.util.UUID;

public record AccountView(long id, UUID userId, String name, String type, double currentValue) {
}
