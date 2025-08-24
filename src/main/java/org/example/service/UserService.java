package org.example.service;

import org.example.entity.AppUser;
import org.example.entity.Role;

import java.util.List;

public interface UserService {
    AppUser saveUser(AppUser user);
    Role  saverole(Role role);
    void addRoleToUser (String username,String roleName);
    AppUser getUser(String username);
    List <AppUser> getUsers();
}
