package org.springmvc.service;

import org.springmvc.model.User;

import java.util.List;

public interface UserService {
    void createUser(User u);
    User readUser(int id);
    void deleteUser(int id);
    void updateUser(User u);
    List<User> getUsers();
}
