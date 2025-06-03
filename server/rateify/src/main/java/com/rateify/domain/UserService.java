package com.rateify.domain;

import com.rateify.data.UserRepository;
import com.rateify.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ValidationService<User> validator = new ValidationService<>();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(int userId) {
        return userRepository.findById(userId);
    }

    public User findByUserName(String username) {
        return userRepository.findByUserName(username);
    }

    public Result<User> add(User user) {
        Result<User> result = new Result<>();

        if (user.getUserId() > 0){
            result.addMessage("userId cannot be set for add operation", ResultType.INVALID);
            return result;
        }

        //TODO: validations
        validator.validate(user, result);
        if (!result.isSuccess()) return result;

        //TODO: duplicate check?
        User finalUser = user;
        boolean exists = findAll().stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(finalUser.getUsername()) &&
                u.getEmail().equalsIgnoreCase(finalUser.getEmail()));
        if (exists) {
            result.addMessage("user already exists!", ResultType.INVALID);
            return result;
        }

        user = userRepository.add(user);
        result.setPayload(user);
        return result;
    }

    public Result<User> update(User user) {
        Result<User> result = new Result<>();

        if (user.getUserId() <= 0){
            result.addMessage("userId must be set for update operation", ResultType.INVALID);
            return result;
        }

        //validate fields
        validator.validate(user, result);
        if (!result.isSuccess()) return result;


        if (!userRepository.update(user)) {
            result.addMessage("userId: %d does not exist!", ResultType.INVALID);
            return result;
        }

        result.setPayload(user);
        return result;
    }

    public boolean deleteById(int userId) {
        return userRepository.deleteById(userId);
    }
}
