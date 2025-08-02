package org.izai.vanegas.dev.cleararchitecture.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;


public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {
}
