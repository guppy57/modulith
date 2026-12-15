package com.guppy57.modulith.users.internal;

import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface UsersRepo extends ListCrudRepository<User, UUID> {
}
