package com.example.demo.model; // Make sure this matches your actual folder path!

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users") // This tells Postgres to create a table named 'users'
@Data // This is Lombok—it automatically creates 'Getters' and 'Setters' for you
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    private boolean isPremium;
}
