package com.applexzs.springboot.pruebaapi.controllers;


import com.applexzs.springboot.pruebaapi.models.User;
import com.applexzs.springboot.pruebaapi.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UserController {

    @Autowired
    private IUserService service;


    @GetMapping
    public List<User> listUsers1() {
        List<User> users = service.listUsers();
        return users;
    }

    @GetMapping("{id}")
    public User findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

    @PutMapping("{id}")
    public User updateUser(@PathVariable Long id ,@RequestBody User user) {
        user.setId(id);
        return service.saveUser(user);
    }

}
