package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
}
