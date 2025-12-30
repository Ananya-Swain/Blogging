package com.blogging.blogApp.controller;

import com.blogging.blogApp.entity.User;
import com.blogging.blogApp.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserTestController {

    private final UserRepository userRepo;

    public UserTestController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping("/test-save")
    public String saveUser() {
        User u = new User();
        u.setName("Ananya");
        u.setEmail("ananya@test.com");
        u.setPassword("12345");

        userRepo.save(u);

        return "Saved!";
    }
}
