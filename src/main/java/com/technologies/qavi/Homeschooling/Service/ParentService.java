package com.technologies.qavi.Homeschooling.Service;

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

    public ParentService(ParentRepository parentRepository, StudentRepository studentRepository) {
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
    }

    public void registerUserAsParent(AppUsers appUsers){
        Parent parent = new Parent();
        parent.setAppUsers(appUsers);
        parentRepository.save(parent);
    }

    public Student registerUserAsStudent(AppUsers appUser){
        AppUsers userDetails = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Parent parent = parentRepository.findByAppUsers_Id(userDetails.getId()).orElseThrow();
        Student student = new Student();
        student.setAppUsers(appUser);
        student.setParent(parent);
        return studentRepository.save(student);
    }

}
