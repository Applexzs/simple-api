package com.applexzs.springboot.pruebaapi.services;

import com.applexzs.springboot.pruebaapi.models.User;

import java.util.List;

public interface IUserService {

    List<User> listUsers();

    User findById(Long id);

    User saveUser(User user);

    void deleteUser(Long id);
}
