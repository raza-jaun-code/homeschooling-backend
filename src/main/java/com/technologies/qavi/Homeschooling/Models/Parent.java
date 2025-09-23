package com.technologies.qavi.Homeschooling.Models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class Parent {

    @Id
    @SequenceGenerator(name = "parent_seq", sequenceName = "parent_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private AppUsers appUsers;


    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Student> students;
}
