package com.example.Kiemtra.controller;

import com.example.Kiemtra.model.Student;
import com.example.Kiemtra.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    @Autowired
    private StudentRepository studentRepo;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute("student") Student student) {
        studentRepo.save(student);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Trả về file login.html
    }
}