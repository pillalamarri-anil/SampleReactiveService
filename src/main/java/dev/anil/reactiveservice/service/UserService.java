package dev.anil.reactiveservice.service;

import dev.anil.reactiveservice.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {

    Mono<User> CreateUser(User user);

    Mono<User> getUserById(Long id);

    Flux<User> getAllUser();

    Flux<User> getUsersAboveAge(int age);
}
