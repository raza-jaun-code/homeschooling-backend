package com.technologies.qavi.Homeschooling.Repository;


import com.technologies.qavi.Homeschooling.Models.Assignment;
import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Models.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment,Integer> {

    @Query("SELECT COUNT(a) FROM Assignment a WHERE a.course.id = :courseId")
    long countAssignmentsByCourseId(@Param("courseId") Long courseId);

    List<Assignment> findAllByCourse(Course course);
    List<Assignment> findAllByCourseIn(List<Course> courses);

    long countByCourse_Parent(Parent parent);
}
