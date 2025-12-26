package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Auth.ApplicationUserDAO;
import com.technologies.qavi.Homeschooling.Auth.ApplicationUserRoles;
import com.technologies.qavi.Homeschooling.Config.PasswordConfig;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Repository.AppUsersRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ParentService {

    private final ParentRepository parentRepository;
    private final StudentRepository studentRepository;
    private final ApplicationUserDAO applicationUserDAO;
    private final AppUsersRepository appUsersRepository;
    private final PasswordConfig passwordConfig;

    public ParentService(ParentRepository parentRepository, PasswordConfig passwordConfig, StudentRepository studentRepository, ApplicationUserDAO applicationUserDAO, AppUsersRepository appUsersRepository) {
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
        this.applicationUserDAO = applicationUserDAO;
        this.appUsersRepository = appUsersRepository;
        this.passwordConfig = passwordConfig;
    }

    public void registerUserAsParent(AppUsers appUsers){
        Parent parent = new Parent();
        parent.setAppUsers(appUsers);
        parentRepository.save(parent);
    }

    public Student registerUserAsStudent(AppUsers appUser){
        appUser.setRole(ApplicationUserRoles.ROLE_STUDENT);
        appUser.setEnabled(true);
        appUser.setPassword(passwordConfig.passwordEncoder().encode(appUser.getPassword()));
        applicationUserDAO.save(appUser);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUsers appUserRepo = appUsersRepository.findByUsername(username);
        Parent parent = parentRepository.findByAppUsers_Id(appUserRepo.getId()).orElseThrow();
        Student student = new Student();
        student.setAppUsers(appUser);
        student.setParent(parent);
        return studentRepository.save(student);
    }

}
