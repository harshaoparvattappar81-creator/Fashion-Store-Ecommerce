package com.fashionstore.dao;

import com.fashionstore.model.User;

import java.util.List;

public interface UserDAO {

    boolean saveUser(User user);

    User getUserById(long userId);

    User getUserByEmail(String email);

    User loginUser(String email, String password);

    List<User> getAllUsers();

    boolean updateUser(User user);

    boolean deleteUser(long userId);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
}