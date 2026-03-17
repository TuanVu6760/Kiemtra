package com.example.Kiemtra.service;

import com.example.Kiemtra.model.Student;
import com.example.Kiemtra.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private StudentRepository studentRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Tìm User trong database
        Student student = studentRepo.findByUsername(username);
        if (student == null) {
            throw new UsernameNotFoundException("Không tìm thấy User!");
        }

        // Trả về User với đúng Username, Password và Role từ DB
        return org.springframework.security.core.userdetails.User
                .withUsername(student.getUsername())
                .password(student.getPassword())
                .authorities(student.getRole()) // Quyền 'STUDENT'
                .build();
    }
}
