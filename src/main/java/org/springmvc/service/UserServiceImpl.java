package org.springmvc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springmvc.DAO.UserDAO;
import org.springmvc.model.User;

import java.util.List;


@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserDAO userDAO;

    @Override
    public void createUser(User u) {
        userDAO.createUser(u);
    }

    @Override
    public User readUser(int id) {
        return userDAO.readUser(id);
    }

    @Override
    public void deleteUser(int id) {
        userDAO.deleteUser(id);
    }

    @Override
    public void updateUser(User u) {
        userDAO.updateUser(u);

    }

    @Override
    public List<User> getUsers() {
        return userDAO.getUsers();
    }
}
