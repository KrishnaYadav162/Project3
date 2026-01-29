package in.ky.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.ky.main.entity.UserEntity;
import in.ky.main.service.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/public/addUser")
    public UserEntity addUser(@RequestBody UserEntity user) {
        return userService.saveUser(user);
    }
}