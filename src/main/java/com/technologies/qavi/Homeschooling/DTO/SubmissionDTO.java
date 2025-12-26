package com.technologies.qavi.Homeschooling.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionDTO {

    private Long id;
    private String assignmentTitle;
    private String courseTitle;
    private LocalDateTime deadline;
    private String submissionURL;
}
