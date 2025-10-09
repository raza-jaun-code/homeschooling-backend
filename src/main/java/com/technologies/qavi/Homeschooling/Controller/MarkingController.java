package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.Marking;
import com.technologies.qavi.Homeschooling.Service.MarkingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/marks")
public class MarkingController {

    private final MarkingService  markingService;

    public MarkingController(MarkingService markingService) {
        this.markingService = markingService;
    }

    @PostMapping
    public Marking marking(@RequestBody Marking marking) {
        return markingService.assignMarks(marking);
    }
}
