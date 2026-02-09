package com.library.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.library.library.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

}
