package com.applexzs.springboot.pruebaapi.services;

import com.applexzs.springboot.pruebaapi.models.User;
import com.applexzs.springboot.pruebaapi.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService implements IUserService{

    @Autowired
    private IUserRepository repository;

    @Transactional(readOnly = true)
    @Override
    public List<User> listUsers() {
        return (List<User>) repository.findAll();
    }

    @Override
    public User findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public User saveUser(User user) {
        return repository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        if(!repository.existsById(id)){
            throw new NoSuchElementException("No existe producto con id: " + id);
        }
        repository.deleteById(id);
    }
}
