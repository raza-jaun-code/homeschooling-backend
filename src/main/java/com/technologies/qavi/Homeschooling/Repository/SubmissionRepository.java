package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SubmissionRepository extends JpaRepository<Submission,Long> {

    @Query("""
        SELECT COUNT(s)\s
        FROM Submission s\s
        WHERE s.student.id = :studentId\s
          AND s.assignment.course.id = :courseId
   \s""")
    long countSubmissionsByStudentAndCourse(
            @Param("studentId") Long studentId,
            @Param("courseId") Long courseId
    );

}
