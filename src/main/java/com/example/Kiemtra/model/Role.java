package com.example.Kiemtra.model;
import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    private String name; // ADMIN hoặc STUDENT

    // Getter và Setter
}