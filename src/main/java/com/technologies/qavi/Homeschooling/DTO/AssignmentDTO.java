package com.technologies.qavi.Homeschooling.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentDTO {

    private String title;
    private String description;
    private Long courseId;
    private LocalDateTime deadline;
}
