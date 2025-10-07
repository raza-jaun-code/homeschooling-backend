package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.*;
import com.technologies.qavi.Homeschooling.Repository.AdminCoursesRepository;
import com.technologies.qavi.Homeschooling.Repository.AdminRepository;
import com.technologies.qavi.Homeschooling.Repository.AppUsersRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminCoursesRepository courseRepository;
    private final AdminRepository adminRepository;
    private final ParentRepository parentRepository;
    private final AppUsersRepository appUsersRepository;

    public AdminService(AdminCoursesRepository courseRepository, AdminRepository adminRepository, ParentRepository parentRepository,AppUsersRepository appUsersRepository) {
        this.courseRepository = courseRepository;
        this.adminRepository = adminRepository;
        this.parentRepository = parentRepository;
        this.appUsersRepository = appUsersRepository;
    }

    public AdminCourses addCourse(AdminCourses course){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long Id = userDetails.getId();
        Admin admin = adminRepository.findByAppUsers_Id(Id).orElseThrow();
        course.setAdmin(admin);
        return courseRepository.save(course);
    }

    public List<AppUsers> displayAllParents(){
        List<Parent>  parents = parentRepository.findAll();
        List<AppUsers> parentsUsers = new ArrayList<>();
        for(Parent parent:parents){
            Optional<AppUsers> parentUser = appUsersRepository.findById(parent.getAppUsers().getId());
            parentUser.ifPresent(parentsUsers::add);
        }
        return parentsUsers;
    }

}
