package com.codingbolt.registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codingbolt.registration.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
