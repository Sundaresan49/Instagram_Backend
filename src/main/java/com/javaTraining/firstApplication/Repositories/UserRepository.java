package com.javaTraining.firstApplication.Repositories;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaTraining.firstApplication.models.User;


public interface UserRepository extends JpaRepository<User,Integer>{
    Optional<User> findByEmail(String email);

}
