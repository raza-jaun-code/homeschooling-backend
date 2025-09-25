package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.DTO.AssignmentDTO;
import com.technologies.qavi.Homeschooling.Models.Assignment;
import com.technologies.qavi.Homeschooling.Service.AssignmentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
