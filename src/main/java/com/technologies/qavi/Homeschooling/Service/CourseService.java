package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Repository.CourseRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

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
}
