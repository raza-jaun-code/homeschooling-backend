package com.technologies.qavi.Homeschooling.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Marking {

    @Id
    @SequenceGenerator(name = "marking_seq",sequenceName = "marking_seq",allocationSize=1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "marking_seq")
    private Long id;

    private Integer marks;

    @OneToOne
    @JoinColumn(name = "submission_id")
    private Submission submission;

}
