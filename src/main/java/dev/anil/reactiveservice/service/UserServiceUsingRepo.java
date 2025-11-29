package dev.anil.reactiveservice.service;

import dev.anil.reactiveservice.model.User;
import dev.anil.reactiveservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Primary
public class UserServiceUsingRepo {

    @Autowired
    private UserRepository userRepository;


    public Mono<User> CreateUser(User user){
        return userRepository.save(user);
    }

    public Mono<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public Flux<User> getAllUser(){
        return userRepository.findAll();
    }

    public Flux<User> getUsersAboveAge(int age) {
        return userRepository.findByAgeGreaterThan(age);
    }
}
