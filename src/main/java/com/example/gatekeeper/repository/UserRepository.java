package com.example.gatekeeper.repository;

import com.example.gatekeeper.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users,Long> {
}
