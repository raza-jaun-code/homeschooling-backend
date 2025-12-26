package com.technologies.qavi.Homeschooling.Service;


import com.technologies.qavi.Homeschooling.DTO.AssignmentDTO;
import com.technologies.qavi.Homeschooling.Models.*;
import com.technologies.qavi.Homeschooling.Repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AssignmentService {

    private final CourseRepository courseRepository;
    private final AssignmentRepository assignmentRepository;
    private final ParentRepository parentRepository;
    private final StudentRepository studentRepository;
    private final SubmissionRepository submissionRepository;

    public AssignmentService(CourseRepository courseRepository, SubmissionRepository submissionRepository,  StudentRepository studentRepository , ParentRepository parentRepository, AssignmentRepository assignmentRepository) {
        this.courseRepository = courseRepository;
        this.assignmentRepository = assignmentRepository;
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
        this.submissionRepository = submissionRepository;
    }

    public Assignment addAssignment(AssignmentDTO assignmentDTO) {
        Long courseId = assignmentDTO.getCourseId();

        // Get logged-in parent
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // safer than casting principal

        Parent parent = parentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        // Get course and ensure it belongs to this parent
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!course.getParent().equals(parent)) {
            throw new RuntimeException("Access denied: Cannot add assignment to this course");
        }

        // Create and save the assignment
        Assignment assignmentToSave = new Assignment();
        assignmentToSave.setCourse(course);
        assignmentToSave.setTitle(assignmentDTO.getTitle());
        assignmentToSave.setDescription(assignmentDTO.getDescription());
        assignmentToSave.setDeadline(assignmentDTO.getDeadline()); // if deadline exists

        return assignmentRepository.save(assignmentToSave);
    }

    public List<Assignment> getAllAssignmentsByCourse(Long courseId) {
        // Get logged-in username
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // safer than casting to entity

        // Get parent from username
        Parent parent = parentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        // Get course and ensure it belongs to the parent
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!course.getParent().equals(parent)) {
            throw new RuntimeException("Access denied: Course does not belong to you");
        }

        // Return all assignments for the course
        return assignmentRepository.findAllByCourse(course);
    }

    public List<Assignment> getAssignmentsForStudentCourse(Long courseId) {
        // 1️⃣ Get logged-in student
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // safer than casting to entity

        Student student = studentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // 2️⃣ Get the parent of the student
        Parent parent = student.getParent();
        if (parent == null) {
            throw new RuntimeException("Student has no parent assigned");
        }

        // 3️⃣ Get the course and ensure it belongs to the parent
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (!course.getParent().equals(parent)) {
            throw new RuntimeException("Access denied: Course does not belong to your parent");
        }

        // 4️⃣ Return all assignments for the course
        return assignmentRepository.findAllByCourse(course);
    }

    public Assignment updateAssignment(Assignment updated, Long assignmentId) {

        // Logged-in parent
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long loggedInUserId = userDetails.getId();

        Parent parent = parentRepository.findByAppUsers_Id(loggedInUserId)
                .orElseThrow();

        // Fetch assignment
        Optional<Assignment> found = assignmentRepository.findById(Math.toIntExact(assignmentId));
        if (found.isEmpty()) return null;

        Assignment existing = found.get();

        // Validate ownership
        if (existing.getCourse().getParent() != parent) return null;

        // Keep same ID & same course
        updated.setId(existing.getId());
        updated.setCourse(existing.getCourse());

        return assignmentRepository.save(updated);
    }

    public List<Assignment> getUpcomingAssignmentsForStudent() {
        // 1️⃣ Get logged-in student username
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        // 2️⃣ Fetch student entity
        Student student = studentRepository.findByAppUsers_Username(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // 3️⃣ Get parent of student
        Parent parent = student.getParent();
        if (parent == null) throw new RuntimeException("Parent not found for student");

        // 4️⃣ Fetch all courses of this parent
        List<Course> parentCourses = courseRepository.findAllByParent_Id(parent.getId());
        if (parentCourses.isEmpty()) return Collections.emptyList();

        // 5️⃣ Fetch all assignments for these courses
        List<Assignment> allAssignments = assignmentRepository.findAllByCourseIn(parentCourses);

        if (allAssignments.isEmpty()) return Collections.emptyList();

        // 6️⃣ Fetch all submissions by this student
        List<Submission> studentSubmissions = submissionRepository.findAllByStudent(student);
        Set<Long> submittedAssignmentIds = studentSubmissions.stream()
                .map(s -> s.getAssignment().getId())
                .collect(Collectors.toSet());

        // 7️⃣ Filter assignments: upcoming + not submitted
        LocalDateTime now = LocalDateTime.now();
        return allAssignments.stream()
                .filter(a -> a.getDeadline() != null && a.getDeadline().isAfter(now))
                .filter(a -> !submittedAssignmentIds.contains(a.getId()))
                .collect(Collectors.toList());
    }

    public String deleteAssignment(Long assignmentId) {

        // Logged-in parent
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUsers userDetails = (AppUsers) auth.getPrincipal();
        Long loggedInUserId = userDetails.getId();

        Parent parent = parentRepository.findByAppUsers_Id(loggedInUserId)
                .orElseThrow();

        Optional<Assignment> found = assignmentRepository.findById(Math.toIntExact(assignmentId));
        if (found.isEmpty()) return "Assignment does not exist.";

        Assignment assignment = found.get();

        // Validate ownership
        if (assignment.getCourse().getParent() != parent)
            return "Operation cannot be done.";

        assignmentRepository.delete(assignment);

        return "Assignment deleted successfully";
    }

}
