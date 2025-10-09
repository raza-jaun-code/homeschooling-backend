package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.DTO.SubmissionDTO;
import com.technologies.qavi.Homeschooling.Models.Submission;
import com.technologies.qavi.Homeschooling.Service.SubmissionService;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("{id}")
    public Submission updateSubmit(@PathVariable Long id,@RequestBody SubmissionDTO submissionDTO){
        return submissionService.updateSubmission(submissionDTO,id);
    }

}
