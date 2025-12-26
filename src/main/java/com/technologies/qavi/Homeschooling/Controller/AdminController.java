package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.AdminCourses;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @GetMapping
    public ResponseEntity<List<AppUsers>> getAllParents(){
        AppUsers currentUser = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Collection<? extends GrantedAuthority> authorities = currentUser.getAuthorities();
        if(!authorities.contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) return ResponseEntity.badRequest().build();
        List<AppUsers> allParents = adminService.displayAllParents();
        return ResponseEntity.ok(allParents);
    }

    @PostMapping("/course")
    public ResponseEntity<AdminCourses> addCourseAsAdmin(@RequestBody AdminCourses course){
        AppUsers currentUser = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Collection<? extends GrantedAuthority> authorities = currentUser.getAuthorities();
        if(!authorities.contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) return ResponseEntity.badRequest().build();
        AdminCourses savedCourse = adminService.addCourse(course);
        return ResponseEntity.ok().body(savedCourse);
    }

}
