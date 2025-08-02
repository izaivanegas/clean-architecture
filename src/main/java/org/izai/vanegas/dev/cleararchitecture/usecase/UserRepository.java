package org.izai.vanegas.dev.cleararchitecture.usecase;

import org.izai.vanegas.dev.cleararchitecture.entity.User;
import java.util.Optional;


public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long id);
}
