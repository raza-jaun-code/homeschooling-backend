package com.technologies.qavi.Homeschooling.Controller;

import com.technologies.qavi.Homeschooling.Models.Marking;
import com.technologies.qavi.Homeschooling.Service.MarkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/marks")
public class MarkingController {

    private final MarkingService  markingService;

    public MarkingController(MarkingService markingService) {
        this.markingService = markingService;
    }

    @PostMapping("/mark")
    public Marking assignMarks(@RequestBody Marking marking) {
        return markingService.assignMarks(marking);
    }

    @GetMapping("/student/average-marks")
    public ResponseEntity<Double> getAverageMarks() {
        Double avg = markingService.getAverageMarksForStudent();
        return ResponseEntity.ok(avg);
    }
}
