package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.DTO.SubmissionDTO;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Assignment;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Models.Submission;
import com.technologies.qavi.Homeschooling.Repository.AssignmentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import com.technologies.qavi.Homeschooling.Repository.SubmissionRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;

    public SubmissionService(SubmissionRepository submissionRepository, AssignmentRepository assignmentRepository,StudentRepository studentRepository){
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.studentRepository = studentRepository;
    }

    public Submission submit(SubmissionDTO submissionDTO, Integer assignmentId){
        Assignment assignment = assignmentRepository.findById(assignmentId).orElseThrow();
        Submission submission = new Submission();
        submission.setSubmissionURL(submissionDTO.getSubmissionURL());
        submission.setAssignment(assignment);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AppUsers appUser =  (AppUsers)authentication.getPrincipal();
        Long id = appUser.getId();
        Student student = studentRepository.findById(Math.toIntExact(id)).orElseThrow();
        submission.setStudent(student);
        return submissionRepository.save(submission);
    }

    public Submission updateSubmission(SubmissionDTO submissionDTO, Long submissionId){
        Submission submission = submissionRepository.findById(submissionId).orElseThrow();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AppUsers appUser =  (AppUsers)authentication.getPrincipal();
        Long id = appUser.getId();
        Student student = studentRepository.findById(Math.toIntExact(id)).orElseThrow();
        if(submission.getStudent() != student) return null;
        submission.setSubmissionURL(submissionDTO.getSubmissionURL());
        return submissionRepository.save(submission);
    }
}
