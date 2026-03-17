package com.example.Kiemtra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Tắt CSRF để POST dữ liệu đăng ký/đăng nhập không bị lỗi 403
                .authorizeHttpRequests(auth -> auth
                        // Cho phép truy cập công khai các trang này theo yêu cầu
                        .requestMatchers("/", "/courses", "/register", "/login", "/images/**", "/css/**").permitAll()

                        // Phân quyền theo yêu cầu Câu 4
                        .requestMatchers("/admin/**").hasAuthority("ADMIN")
                        .requestMatchers("/enroll/**").hasAuthority("STUDENT")

                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login") // Trang đăng nhập tự tạo
                        .defaultSuccessUrl("/", true) // Đăng nhập xong về trang danh sách học phần
                        .failureUrl("/login?error=true") // Nếu sai thì quay lại trang login và báo lỗi
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    // CỰC KỲ QUAN TRỌNG: Vì mật khẩu trong DB của bạn là text thuần (vd: tuanvu6760)
    // Nếu không có Bean này, Spring sẽ báo lỗi "Bad credentials" dù bạn nhập đúng.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}