package com.rateify.domain;

import com.rateify.data.UserRepository;
import com.rateify.model.Review;
import com.rateify.model.User;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final ReviewService reviewService;
    private final ValidationService<User> validator = new ValidationService<>();

    public UserService(UserRepository userRepository, ReviewService reviewService) {
        this.userRepository = userRepository;
        this.reviewService = reviewService;
    }

    public List<User> findAll() {
        List<Review> reviews = reviewService.findAll();
        List<User> users = userRepository.findAll();

        //add user posted reviews
        if (users.size() > 0){
            for (User user : users) {
                List<Review> userPostedReviews =
                        reviews.stream().filter(r -> r.getUserId() == user.getUserId()).toList();
                user.setUserReviews(userPostedReviews);
            }
        }

        return users;
    }

    public User findById(int userId) {
        //add user posted reviews
        List<Review> postedReviews = reviewService.findAll()
                .stream().filter(r -> r.getUserId() == userId).toList();

        User user = userRepository.findById(userId);
        if (user != null) user.setUserReviews(postedReviews);
        return user;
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

        // validations api to validate fields
        validator.validate(user, result);
        if (!result.isSuccess()) {
            return result;
        }

        //TODO: dup check constraints?
         duplicateCheck(user, result, "add");

        if (!result.isSuccess()) return result;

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

        //TODO:duplicate usernames? emails?
//        duplicateCheck(user, result, "update");

        if (!userRepository.update(user)) {
            result.addMessage(String.format("userId: %d does not exist!", user.getUserId()), ResultType.INVALID);
            return result;
        }

        return result;
    }

    public boolean deleteById(int userId) {
        return userRepository.deleteById(userId);
    }

    //additional operations
    public List<Review> getUserReviews(int userId) {
        //get reviews made by user
        return reviewService.findAll().stream().filter(r -> r.getUserId() == userId).toList();
    }


    //helper method
    private void duplicateCheck(User user, Result<User> result, String operation) {
        boolean usernameExists = findAll().stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(user.getUsername()));

        boolean emailExists = findAll().stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(user.getEmail()));

        boolean userExists = usernameExists && emailExists;

        if (operation.equalsIgnoreCase("add") && userExists) {
            result.addMessage("a user account already exists!", ResultType.INVALID);
        }

        if (operation.equalsIgnoreCase("update") && usernameExists){
            result.addMessage("username is taken", ResultType.INVALID);
        }
    }
}
