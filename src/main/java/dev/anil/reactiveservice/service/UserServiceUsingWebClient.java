package dev.anil.reactiveservice.service;

import dev.anil.reactiveservice.model.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class UserServiceUsingWebClient implements UserService {

    private final WebClient webClient;

    public UserServiceUsingWebClient(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<User> CreateUser(User user) {
        return null;
    }

    @Override
    public Mono<User> getUserById(Long id) {

        return webClient.get()
                .uri("/users/{id}", id)
                .retrieve()
                .bodyToMono(User.class)
                .timeout(Duration.ofSeconds(5))
                .onErrorResume(
                        throwable -> {
                            // Handle timeout or other errors
                            return Mono.empty();
                        }
                );
    }

    @Override
    public Flux<User> getAllUser() {
        return webClient.get().
                uri("api/users").
                retrieve().
                bodyToFlux(User.class)
                .timeout(Duration.ofSeconds(5))
                .onErrorResume(
                        throwable -> {
                            return Flux.empty();
                        }
                );
    }

    @Override
    public Flux<User> getUsersAboveAge(int age) {
        return webClient.get().uri("api/users/aboveAge/{age}", age)
                .retrieve()
                .bodyToFlux(User.class)
                .timeout(Duration.ofSeconds(5))
                .onErrorResume(
                        throwable -> {
                            return Flux.empty();
                        }
                );
    }
}
