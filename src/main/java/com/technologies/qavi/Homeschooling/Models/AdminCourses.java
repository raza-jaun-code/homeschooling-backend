package com.technologies.qavi.Homeschooling.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class AdminCourses {

    @Id
    @SequenceGenerator(name = "admin_course_seq",sequenceName = "admin_course_seq",allocationSize=1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "admin_course_seq")
    private Long id;

    private String title;

    private String description;

    private String thumbnail;

    private String code;

    @ManyToOne
    @JoinColumn(name = "admin_id", referencedColumnName = "id")
    private Admin admin;
}
