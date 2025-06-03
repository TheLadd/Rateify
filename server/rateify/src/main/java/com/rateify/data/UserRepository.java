package com.rateify.data;

import com.rateify.model.User;

import java.util.List;

public interface UserRepository {

    List<User> findAll();

    User findById(int userId);

    User findByUserName(String username);

    User add(User user);

    boolean update(User user);

    boolean deleteById(int userId);
}