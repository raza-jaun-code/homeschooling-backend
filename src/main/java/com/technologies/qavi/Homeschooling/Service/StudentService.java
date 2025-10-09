package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Repository.AssignmentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import com.technologies.qavi.Homeschooling.Repository.SubmissionRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final StudentRepository studentRepository;

    public  StudentService(SubmissionRepository submissionRepository, AssignmentRepository assignmentRepository, StudentRepository studentRepository) {
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.studentRepository = studentRepository;
    }

    public long trackingProgress(Long CourseID){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long userID = userDetails.getId();
        Student student = studentRepository.findById(Math.toIntExact(userID)).orElseThrow();
        Long studentID = student.getId();
        long totalSubmissions = submissionRepository.countSubmissionsByStudentAndCourse(studentID,CourseID);
        long totalAssignments = assignmentRepository.countAssignmentsByCourseId(CourseID);
        return totalSubmissions / totalAssignments;
    }
}
