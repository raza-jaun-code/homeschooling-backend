package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Service.StudentService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @RequestMapping("/track/{id}")
    public long trackProgress(@PathVariable Long id){
        return studentService.trackingProgress(id);
    }


}
