package com.example.SCS_MMS.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.SCS_MMS.Service.UsersService;

@RestController
public class UsersController {
    final private UsersService userService;

    public UsersController(UsersService userService) {
        this.userService = userService;
    }
    
    
}
