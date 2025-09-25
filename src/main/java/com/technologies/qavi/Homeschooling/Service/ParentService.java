package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Auth.ApplicationUserDAO;
import com.technologies.qavi.Homeschooling.Auth.ApplicationUserRoles;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ParentService {

    private final ParentRepository parentRepository;
    private final StudentRepository studentRepository;
    private final ApplicationUserDAO applicationUserDAO;

    public ParentService(ParentRepository parentRepository, StudentRepository studentRepository, ApplicationUserDAO applicationUserDAO) {
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
        this.applicationUserDAO = applicationUserDAO;
    }

    public void registerUserAsParent(AppUsers appUsers){
        Parent parent = new Parent();
        parent.setAppUsers(appUsers);
        parentRepository.save(parent);
    }

    public Student registerUserAsStudent(AppUsers appUser){
        appUser.setRole(ApplicationUserRoles.ROLE_STUDENT);
        applicationUserDAO.save(appUser);
        AppUsers userDetails = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Parent parent = parentRepository.findByAppUsers_Id(userDetails.getId()).orElseThrow();
        Student student = new Student();
        student.setAppUsers(appUser);
        student.setParent(parent);
        return studentRepository.save(student);
    }

}
