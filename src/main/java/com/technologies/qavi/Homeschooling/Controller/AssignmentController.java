package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.DTO.AssignmentDTO;
import com.technologies.qavi.Homeschooling.Models.Assignment;
import com.technologies.qavi.Homeschooling.Service.AssignmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService){
        this.assignmentService = assignmentService;
    }

    @PostMapping
    public Assignment addAssignment(@RequestBody AssignmentDTO assignment){
        return assignmentService.addAssignment(assignment);
    }

    @GetMapping("/course/{courseId}")
    public List<Assignment> getAssignmentsByCourse(@PathVariable Long courseId) {
        return assignmentService.getAllAssignmentsByCourse(courseId);
    }

    @PutMapping("/{assignmentId}")
    public Assignment updateAssignment(@RequestBody Assignment assignment, @PathVariable Long assignmentId) {
        return assignmentService.updateAssignment(assignment, assignmentId);
    }

    @PostMapping("/{assignmentId}")
    public String deleteAssignment(@PathVariable Long assignmentId) {
        return assignmentService.deleteAssignment(assignmentId);
    }

    @GetMapping("/student/course/{courseId}")
    public List<Assignment> getAssignmentsByCourseStudent(@PathVariable Long courseId) {
        return assignmentService.getAssignmentsForStudentCourse(courseId);
    }

    @GetMapping("/student/upcoming")
    public List<Assignment> getUpcomingAssignments() {
        return assignmentService.getUpcomingAssignmentsForStudent();
    }
}
