package com.example.Kiemtra.controller;

import com.example.Kiemtra.model.Course;
import com.example.Kiemtra.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CourseController {
    @Autowired
    private CourseService service;

    // 1. Trang chủ: Mặc định hiển thị trang 1
    @GetMapping("/")
    public String viewHomePage(Model model) {
        return listByPage(1, model);
    }

    // 2. Xử lý phân trang: Đây là phần quan trọng nhất để sửa lỗi 500
    @GetMapping("/page/{pageNum}")
    public String listByPage(@PathVariable(name = "pageNum") int pageNum, Model model) {
        // Lấy dữ liệu từ Service (Giả sử mỗi trang có 5 dòng)
        Page<Course> page = service.listAll(pageNum);

        List<Course> listCourses = page.getContent();

        // TRUYỀN DỮ LIỆU RA MODEL (Phải khớp tên biến trong index.html)
        model.addAttribute("currentPage", pageNum);       //
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("listCourses", listCourses);

        return "index";
    }

    // 3. Hiển thị Form thêm mới (Câu 2)
    @GetMapping("/admin/course/new")
    public String showNewCourseForm(Model model) {
        Course course = new Course();
        model.addAttribute("course", course);
        // model.addAttribute("listCategories", service.listCategories()); // Nếu cần chọn loại
        return "course_form";
    }

    // 4. Lưu học phần
    @PostMapping("/admin/course/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        service.save(course);
        return "redirect:/";
    }

    // 5. Xóa học phần
    @GetMapping("/admin/course/delete/{id}")
    public String deleteCourse(@PathVariable(name = "id") Long id) {
        service.delete(id);
        return "redirect:/";
    }

}