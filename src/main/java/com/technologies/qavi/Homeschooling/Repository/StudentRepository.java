package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
    Optional<Student> findByAppUsers_Id(Long appUserId);
    Optional<Student> findByAppUsers_Username(String username);
}
