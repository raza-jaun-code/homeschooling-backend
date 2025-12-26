package com.technologies.qavi.Homeschooling.Repository;

import com.technologies.qavi.Homeschooling.Models.Marking;
import com.technologies.qavi.Homeschooling.Models.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkingRepository extends JpaRepository<Marking,Long> {
    List<Marking> findAllBySubmission_IdIn(List<Long> submissionIds);
}
