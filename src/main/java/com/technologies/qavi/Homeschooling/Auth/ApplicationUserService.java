package com.technologies.qavi.Homeschooling.Auth;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ApplicationUserService implements UserDetailsService {

    private final ApplicationUserDAO applicationUserDao;

    public ApplicationUserService(ApplicationUserDAO applicationUserDao) {
        this.applicationUserDao = applicationUserDao;
    }

    @Override
    public AppUsers loadUserByUsername(String username) throws UsernameNotFoundException {
        return applicationUserDao.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
