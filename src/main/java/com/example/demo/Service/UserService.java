package com.example.demo.Service;

import com.example.demo.Model.UserModel;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service

public class UserService {
    private final UserRepository repository ;
    public UserService (UserRepository repository){
        this.repository=repository;
    }


    public UserModel addRequest (UserModel userModel){
        return repository.save(userModel);
    }

}
