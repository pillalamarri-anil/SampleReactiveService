package dev.anil.reactiveservice.repository;


import dev.anil.reactiveservice.model.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface UserRepository extends ReactiveCrudRepository<User, Long> {

    Flux<User> findByAgeGreaterThan(int age);
}
