package dev.anil.reactiveservice.Controller;

import dev.anil.reactiveservice.model.User;
import dev.anil.reactiveservice.service.UserServiceUsingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
public class Controller {

    @Autowired
    private UserServiceUsingRepo userService;

    @GetMapping("/{id}")
    public Mono<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping()
    public Mono<User> CreateUser(@RequestBody User user) {
        return userService.CreateUser(user);
    }

    @GetMapping
    public Flux<User> getAllUser() {
        return userService.getAllUser();
    }

    @GetMapping("/aboveAge/{age}")
    public Flux<User> getUsersAboveAge(@PathVariable int age) {
        return userService.getUsersAboveAge(age);
    }
}
