package ru.sergey_white.observerexample.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.sergey_white.observerexample.service.UserService;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public void add(@RequestParam String userName, @RequestParam String email) {
        userService.addUser(userName, email);
    }

}
