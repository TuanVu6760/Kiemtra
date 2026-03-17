package com.example.Kiemtra.service;

import com.example.Kiemtra.model.Course;
import com.example.Kiemtra.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository repo;

    public Page<Course> listAll(int pageNum) {
        // PageRequest.of(trang_hien_tai, so_phan_tu_moi_trang)
        Pageable pageable = PageRequest.of(pageNum - 1, 5);
        return repo.findAll(pageable);
    }

    public void save(Course course) { repo.save(course); }

    public Course get(Long id) { return repo.findById(id).get(); }

    public void delete(Long id) { repo.deleteById(id); }
}