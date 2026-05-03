package com.applexzs.springboot.pruebaapi.repositories;

import com.applexzs.springboot.pruebaapi.models.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IUserRepository extends CrudRepository<User, Long> {
}
