package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Auth.ApplicationUserDAO;
import com.technologies.qavi.Homeschooling.Auth.ApplicationUserRoles;
import com.technologies.qavi.Homeschooling.Config.PasswordConfig;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final PasswordConfig passwordConfig;
    private final ApplicationUserDAO applicationUserDao;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ParentService  parentService;

    public UserService(PasswordConfig passwordConfig, ApplicationUserDAO applicationUserDao, AuthenticationManager authenticationManager, JwtService jwtService, ParentService parentService) {
        this.passwordConfig = passwordConfig;
        this.applicationUserDao = applicationUserDao;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.parentService = parentService;
    }


    public AppUsers register(AppUsers appUsers){
        appUsers.setRole(ApplicationUserRoles.ROLE_USER);
        appUsers.setEnabled(true);
        appUsers.setPassword(passwordConfig.passwordEncoder().encode(appUsers.getPassword()));
        AppUsers appUser = applicationUserDao.save(appUsers);
        parentService.registerUserAsParent(appUser);
        appUser.setPassword(null);
        return appUser;
    }

    public String login(AppUsers appUsers){
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(appUsers.getUsername(), appUsers.getPassword())
            );

            if (authentication.isAuthenticated()) {
                return jwtService.generateToken(appUsers);
            }
            return "unsuccessful";
        } catch (BadCredentialsException e) {
            return "unsuccessful";
        }
    }
}
