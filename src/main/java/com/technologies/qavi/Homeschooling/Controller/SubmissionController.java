package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.DTO.SubmissionDTO;
import com.technologies.qavi.Homeschooling.Models.Submission;
import com.technologies.qavi.Homeschooling.Service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/submission")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService){
        this.submissionService = submissionService;
    }

    @PostMapping("{id}")
    public Submission submit(@PathVariable Integer id,@RequestBody SubmissionDTO submissionDTO){
        return submissionService.submit(submissionDTO,id);
    }

    @PutMapping("{id}")
    public Submission updateSubmit(@PathVariable Long id,@RequestBody SubmissionDTO submissionDTO){
        return submissionService.updateSubmission(submissionDTO,id);
    }

    @GetMapping("/my-submissions")
    public ResponseEntity<List<SubmissionDTO>> getMySubmissions() {
        List<SubmissionDTO> submissions = submissionService.getSubmissionsForStudent();
        return ResponseEntity.ok(submissions);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats(Authentication auth) {
        String username = auth.getName();
        return ResponseEntity.ok(submissionService.getStudentStats(username));
    }

    @GetMapping("/all-submissions")
    public List<Submission> getAllStudentSubmissions() {
        return submissionService.getAllStudentSubmissions();
    }
}
