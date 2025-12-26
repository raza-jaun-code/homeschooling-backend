package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Service.ParentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/parent")
public class ParentController {

    private final ParentService parentService;

    public  ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    @PostMapping("/signup")
    public Student studentSignup(@RequestBody AppUsers appUser){
        return parentService.registerUserAsStudent(appUser);
    }


}
