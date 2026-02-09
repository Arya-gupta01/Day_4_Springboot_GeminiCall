package com.example.demo.Controller;


import com.example.demo.Model.UserModel;
import com.example.demo.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService service;
    public UserController (UserService service ){
        this.service =service;

    }
    @PostMapping("/add-request")
    public UserModel addRequest ( @RequestBody UserModel userRequest ){
        return service.addRequest(userRequest);
    }
}
