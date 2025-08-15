package org.springmvc.DAO;

import org.springmvc.model.User;

import java.util.List;

public interface UserDAO {
    void createUser(User u);

    User readUser(int id);

    void deleteUser(int id);

    void updateUser(User u);

    List<User> getUsers();

}
