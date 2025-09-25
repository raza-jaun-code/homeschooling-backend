package com.technologies.qavi.Homeschooling.Service;


import com.technologies.qavi.Homeschooling.DTO.AssignmentDTO;
import com.technologies.qavi.Homeschooling.Models.Assignment;
import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Repository.AssignmentRepository;
import com.technologies.qavi.Homeschooling.Repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class AssignmentService {

    private final CourseRepository courseRepository;
    private final AssignmentRepository assignmentRepository;

    public AssignmentService(CourseRepository courseRepository, AssignmentRepository assignmentRepository) {
        this.courseRepository = courseRepository;
        this.assignmentRepository = assignmentRepository;
    }

    public Assignment addAssignment(AssignmentDTO assignment){
        Long CourseId =  assignment.getCourseId();
        Course course = courseRepository.findById(CourseId).orElseThrow();
        Assignment assignment_to_save = new Assignment();
        assignment_to_save.setCourse(course);
        assignment_to_save.setDescription(assignment.getDescription());
        assignment_to_save.setTitle(assignment.getTitle());
        return assignmentRepository.save(assignment_to_save);
    }

}
