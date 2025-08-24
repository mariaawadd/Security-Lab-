package org.example.repository;

import org.example.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<AppUser,Long> {

AppUser findByUsername(String username);

}
