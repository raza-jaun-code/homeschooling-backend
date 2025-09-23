package com.technologies.qavi.Homeschooling.Auth;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApplicationUserDAO extends JpaRepository<AppUsers,Long> {

    Optional<AppUsers> findByUsername(String username);
}
