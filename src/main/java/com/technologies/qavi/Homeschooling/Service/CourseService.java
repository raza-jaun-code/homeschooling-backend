package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.*;
import com.technologies.qavi.Homeschooling.Repository.AdminRepository;
import com.technologies.qavi.Homeschooling.Repository.CourseRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CourseService {

    private final CourseRepository courseRepository;
    private final ParentRepository parentRepository;
    private final StudentRepository studentRepository;

    public CourseService(CourseRepository courseRepository, StudentRepository studentRepository , ParentRepository parentRepository){
        this.courseRepository = courseRepository;
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
    }

    public Course saveCourse(Course course){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long Id = userDetails.getId();
        Parent parent = parentRepository.findByAppUsers_Id(Id).orElseThrow();
        course.setParent(parent);
        return courseRepository.save(course);
    }

    public Course updateCourse(Course course, Long courseId){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long Id = userDetails.getId();
        Parent parent = parentRepository.findByAppUsers_Id(Id).orElseThrow();
        Optional<Course> courseFound = courseRepository.findById(courseId);
        if(courseFound.isEmpty() || courseFound.get().getParent() != parent) return null;
        course.setId(courseFound.get().getId());
        course.setParent(parent);
        return courseRepository.save(course);
    }

    public String deleteCourse(Long courseId){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long Id = userDetails.getId();
        Parent parent = parentRepository.findByAppUsers_Id(Id).orElseThrow();
        Optional<Course> courseFound = courseRepository.findById(courseId);
        if(courseFound.isEmpty() || courseFound.get().getParent() != parent) return "Operation cannot be done.";
        courseRepository.delete(courseFound.get());
        return "Course deleted successfully";
    }

    public List<Course> getAllCourses() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long userId = userDetails.getId();

        Parent parent = parentRepository.findByAppUsers_Id(userId).orElseThrow();

        // ✅ Match by owner_id
        return courseRepository.findAllByParent_Id(parent.getId());
//        log.info(courses.getFirst().getTitle());
    }

    public List<Course> getCoursesForStudent() {
        // Get logged-in student
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long userId = userDetails.getId();

        // Fetch the student entity
        Student student = studentRepository.findByAppUsers_Id(userId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Get the parent of the student
        Parent parent = student.getParent();
        if (parent == null) {
            return Collections.emptyList(); // student has no parent assigned
        }

        // Fetch all courses for that parent
        return courseRepository.findAllByParent_Id(parent.getId());
    }
}
