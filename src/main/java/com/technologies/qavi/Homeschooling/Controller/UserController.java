package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService =userService;
    }

    @PostMapping("/register")
    public AppUsers RegisterUserAsParent(@RequestBody AppUsers appUsers){
          return userService.register(appUsers);
    }

    @PostMapping("/login")
    public String LoginUser(@RequestBody AppUsers appUsers){
        return userService.login(appUsers);
    }

}
