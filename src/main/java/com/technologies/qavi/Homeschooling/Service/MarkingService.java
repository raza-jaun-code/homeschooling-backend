package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.*;
import com.technologies.qavi.Homeschooling.Repository.MarkingRepository;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import com.technologies.qavi.Homeschooling.Repository.StudentRepository;
import com.technologies.qavi.Homeschooling.Repository.SubmissionRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarkingService {

    private final MarkingRepository markingRepository;
    private final ParentRepository parentRepository;
    private final SubmissionRepository submissionRepository;
    private final StudentRepository studentRepository;

    public MarkingService(MarkingRepository markingRepository, StudentRepository studentRepository, SubmissionRepository submissionRepository,ParentRepository parentRepository) {
        this.markingRepository = markingRepository;
        this.parentRepository = parentRepository;
        this.submissionRepository = submissionRepository;
        this.studentRepository = studentRepository;
    }

    public Marking assignMarks(Marking marking) {
        Long submissionId = marking.getSubmission().getId();

        // Fetch submission from DB
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        Student student = submission.getStudent();
        if (student == null) {
            throw new RuntimeException("Submission has no associated student");
        }

        Parent parent = student.getParent();
        if (parent == null) {
            throw new RuntimeException("Student has no associated parent");
        }

        // Check current parent
        AppUsers appUsers = (AppUsers) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long currParentId = appUsers.getId();
        Parent currParent = parentRepository.findByAppUsers_Id(currParentId)
                .orElseThrow(() -> new RuntimeException("Current parent not found"));

        if (!parent.getId().equals(currParent.getId())) {
            throw new RuntimeException("Unauthorized: Cannot assign marks to this student");
        }

        // Set the fetched submission to marking before saving
        marking.setSubmission(submission);

        return markingRepository.save(marking);
    }

    public Double getAverageMarksForStudent() {
        // Get logged-in student
        AppUsers appUsers = (AppUsers) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        Student student = studentRepository.findByAppUsers_Id(appUsers.getId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Get all submissions of this student
        List<Submission> submissions = submissionRepository.findAllByStudent(student);

        if (submissions.isEmpty()) {
            return 0.0; // No submissions, average = 0
        }

        // Get all submission IDs
        List<Long> submissionIds = submissions.stream()
                .map(Submission::getId)
                .collect(Collectors.toList());

        // Get all markings for these submission IDs
        List<Marking> markings = markingRepository.findAllBySubmission_IdIn(submissionIds);

        if (markings.isEmpty()) {
            return 0.0; // No marks yet
        }

        // Compute average
        double average = markings.stream()
                .mapToInt(Marking::getMarks)
                .average()
                .orElse(0.0);

        return average;
    }
}
