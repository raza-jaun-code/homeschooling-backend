package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.DTO.SubmissionDTO;
import com.technologies.qavi.Homeschooling.Models.*;
import com.technologies.qavi.Homeschooling.Repository.AssignmentRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import com.technologies.qavi.Homeschooling.Repository.SubmissionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;

    public SubmissionService(SubmissionRepository submissionRepository, ParentRepository parentRepository ,AssignmentRepository assignmentRepository,StudentRepository studentRepository){
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.studentRepository = studentRepository;
        this.parentRepository = parentRepository;
    }

    public Submission submit(SubmissionDTO submissionDTO, Integer assignmentId){
        Assignment assignment = assignmentRepository.findById(assignmentId).orElseThrow();
        log.info(assignment.getTitle());
        Submission submission = new Submission();
        submission.setSubmissionURL(submissionDTO.getSubmissionURL());
        submission.setAssignment(assignment);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AppUsers appUser =  (AppUsers)authentication.getPrincipal();
        Long id = appUser.getId();
        log.info(id.toString());
        Student student = studentRepository.findByAppUsers_Id(id).orElseThrow();
        submission.setStudent(student);
        return submissionRepository.save(submission);
    }

    public Map<String, Long> getStudentStats(String username) {

        Student student = studentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Parent parent = student.getParent();

        long totalAssignmentsPostedByParent =
                assignmentRepository.countByCourse_Parent(parent);

        long uniqueAssignmentsSubmitted =
                submissionRepository.countUniqueAssignmentsSubmittedByStudent(student);

        Map<String, Long> stats = new HashMap<>();
        stats.put("totalAssignmentsByParent", totalAssignmentsPostedByParent);
        stats.put("uniqueAssignmentsSubmitted", uniqueAssignmentsSubmitted);

        return stats;
    }

    public List<Submission> getAllStudentSubmissions() {
        AppUsers appUsers = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long parentId = appUsers.getId();
        Parent parent = parentRepository.findByAppUsers_Id(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        return submissionRepository.findAllByStudentParentAndNoMarks(parent);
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

    public List<SubmissionDTO> getSubmissionsForStudent() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Student student = studentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Submission> submissions = submissionRepository.findAllByStudent(student);

        return submissions.stream().map(s -> new SubmissionDTO(
                s.getId(),
                s.getAssignment().getTitle(),
                s.getAssignment().getCourse().getTitle(),
                s.getAssignment().getDeadline(),
                s.getSubmissionURL()
        )).collect(Collectors.toList());
    }
}
