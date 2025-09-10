package org.semennikov.service;

import org.semennikov.dao.UserDao;
import org.semennikov.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserDao userDao;

    @Autowired
    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User createUser(String username) {
        User user = new User(null, username);
        return userDao.createUser(user);
    }

    public Optional<User> getUserById(Long id) {
        return userDao.getUserById(id);
    }

    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    public Optional<User> updateUser(Long id, String newUsername) {
        Optional<User> userOptional = userDao.getUserById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setUsername(newUsername);
            return Optional.of(userDao.updateUser(user));
        }
        return Optional.empty();
    }

    public boolean deleteUser(Long id) {
        return userDao.deleteUser(id);
    }
}
