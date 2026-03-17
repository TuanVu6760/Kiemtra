package com.example.Kiemtra.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    // Một danh mục có nhiều học phần
    // mappedBy = "category" trỏ tới tên biến 'category' trong file Course.java
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Course> courses;

    // --- Constructors ---
    public Category() {}

    public Category(String name) {
        this.name = name;
    }

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}