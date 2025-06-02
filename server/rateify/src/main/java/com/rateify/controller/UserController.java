package com.rateify.controller;

import com.rateify.data.LikeRepository;
import com.rateify.data.UserRepository;
import com.rateify.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {})  //TODO
@RequestMapping("/api/user")
public class UserController {
    private UserRepository userRepository;
    private LikeRepository likeRepository;


    public UserController(UserRepository userRepository, LikeRepository likeRepository) {
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
    }

    @GetMapping
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> findById(@PathVariable int userId) {
        return null;
    }
}
