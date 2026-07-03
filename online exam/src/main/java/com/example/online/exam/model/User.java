package com.exam.saas.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User{
    @Id
    @GenerateedValue(strategy =GenerationType.IDENTITY)
    private Long id;

    @Column( nullable = false, unique = true)
    private String username;

    @column(nullable = false)
    private String password;

    private String role;

}