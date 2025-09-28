package com.demo_security.repo;

import com.demo_security.model.UsersDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UsersDetails, Integer> {
    UsersDetails findByUsername(String username);
}
