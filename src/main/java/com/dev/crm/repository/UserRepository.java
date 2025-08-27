package com.dev.crm.repository;

import com.dev.crm.domain.user.Role;
import com.dev.crm.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByIdAndEnabledIsTrue(Long id);

    Optional<User> findByEmailIgnoreCase(String email);

    List<User> findAllByRole(Role role);
}
