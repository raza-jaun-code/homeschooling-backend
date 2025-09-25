package com.technologies.qavi.Homeschooling.Repository;


import com.technologies.qavi.Homeschooling.Models.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment,Integer> {

}
