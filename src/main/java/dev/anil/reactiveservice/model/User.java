package dev.anil.reactiveservice.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter

@Table("users")
public class User {

    @Id
    private Long id;

    @Column
    private String name;

    @Column
    private int age;

}
