package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course){
        return courseService.saveCourse(course);
    }

    @PutMapping("/{courseID}")
    public Course updateCourse(@RequestBody Course course, @PathVariable Long courseID){
        return courseService.updateCourse(course,courseID);
    }

    @PostMapping("/{courseID}")
    public String deleteCourse(@PathVariable Long courseID){
        return courseService.deleteCourse(courseID);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/student")
    public List<Course> getStudentCourses() {
        return courseService.getCoursesForStudent();
    }
}
