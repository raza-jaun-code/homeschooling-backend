package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Marking;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Repository.MarkingRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class MarkingService {

    private final MarkingRepository markingRepository;
    private final ParentRepository parentRepository;

    public MarkingService(MarkingRepository markingRepository,ParentRepository parentRepository) {
        this.markingRepository = markingRepository;
        this.parentRepository = parentRepository;
    }

    public Marking assignMarks(Marking marking) {
        Student student = marking.getSubmission().getStudent();
        Parent parent = student.getParent();
        AppUsers appUsers = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long Id = appUsers.getId();
        Parent curr_parent = parentRepository.findByAppUsers_Id(Id).orElseThrow();
        if(parent != curr_parent) return null;
        return markingRepository.save(marking);
    }
}
