package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Models.Student;
import com.technologies.qavi.Homeschooling.Models.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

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

    List<Submission> findAllByStudent(Student student);

    @Query("SELECT COUNT(DISTINCT s.assignment.id) FROM Submission s WHERE s.student = :student")
    long countUniqueAssignmentsSubmittedByStudent(@Param("student") Student student);

    List<Submission> findAllByStudent_Parent(Parent parent);

    @Query("""
    SELECT s FROM Submission s 
    LEFT JOIN Marking m ON m.submission = s
    WHERE s.student.parent = :parent AND m.id IS NULL
""")
    List<Submission> findAllByStudentParentAndNoMarks(@Param("parent") Parent parent);

}
