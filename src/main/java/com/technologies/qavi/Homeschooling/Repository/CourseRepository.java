package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Course;
import com.technologies.qavi.Homeschooling.Models.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
    List<Course> findAllByParent_Id(Long ownerId);
}
