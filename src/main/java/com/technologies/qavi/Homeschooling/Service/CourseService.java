package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Repository.CourseRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final ParentRepository parentRepository;

    public CourseService(CourseRepository courseRepository, ParentRepository parentRepository){
        this.courseRepository = courseRepository;
        this.parentRepository = parentRepository;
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
}
