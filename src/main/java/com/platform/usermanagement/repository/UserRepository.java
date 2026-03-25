package com.platform.usermanagement.repository;

import com.platform.usermanagement.model.User;
import java.util.Optional;

public interface UserRepository {

    Optional<User> findByEmail(String email);

    User save(User user);
}