package com.rateify.domain;

import com.rateify.data.UserRepository;
import com.rateify.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(int userId) {
        return userRepository.findById(userId);
    }

    public Result<User> add(User user) {
        Result<User> result = new Result<>();

        if (user.getUserId() > 0){
            result.addMessage("userId cannot be set for add operation");
            return result;
        }

        //TODO: validations

        user = userRepository.add(user);
        result.setPayload(user);
        return result;
    }

    public Result<User> update(User user) {
        Result<User> result = new Result<>();

        if (user.getUserId() <= 0){
            result.addMessage("userId must be set for update operation");
            return result;
        }

        if (!userRepository.update(user)) {
            result.addMessage("update failed");
            return result;
        }

        //TODO:set payload?
        return result;
    }

    public boolean deleteById(int userId) {
        return userRepository.deleteById(userId);
    }
}
