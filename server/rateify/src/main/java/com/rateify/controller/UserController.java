package com.rateify.controller;

import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
import com.rateify.domain.UserService;
import com.rateify.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {})  //TODO
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    public List<User> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> findById(@PathVariable int userId) {
        User user = userService.findById(userId);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<?> findByUsername(@PathVariable String username) {
        try {
            User user = userService.findByUserName(username);
            if (user == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();  // Logs full error to console
            return new ResponseEntity<>("Internal Server Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody User user) {
        Result<User> result = userService.add(user);
//        if (result.getResultType() == ResultType.INVALID) {//TODO CLEAN UP CODE
//            return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
//        }

        return result.isSuccess() ? new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED) : ErrorResponse.build(result);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<?> update(@RequestBody User user, @PathVariable int userId) {
        if (user.getUserId() != userId) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        Result<User> result = userService.update(user);
//        if (result.getResultType() == ResultType.INVALID) {//TODO CLEAN UP CODE
//            return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
//        }
//        if (result.getResultType() == ResultType.NOT_FOUND) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }

        return result.isSuccess() ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : ErrorResponse.build(result);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> delete(@PathVariable int userId) {
        if (!userService.deleteById(userId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
