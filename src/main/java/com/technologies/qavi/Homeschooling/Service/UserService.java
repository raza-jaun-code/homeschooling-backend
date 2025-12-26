package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Auth.ApplicationUserDAO;
import com.technologies.qavi.Homeschooling.Auth.ApplicationUserRoles;
import com.technologies.qavi.Homeschooling.Config.PasswordConfig;
import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Repository.AppUsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {

    private final PasswordConfig passwordConfig;
    private final ApplicationUserDAO applicationUserDao;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ParentService  parentService;
    private final AppUsersRepository appUsersRepository;

    public UserService(PasswordConfig passwordConfig, ApplicationUserDAO applicationUserDao, AuthenticationManager authenticationManager, JwtService jwtService, ParentService parentService, AppUsersRepository appUsersRepository) {
        this.passwordConfig = passwordConfig;
        this.applicationUserDao = applicationUserDao;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.parentService = parentService;
        this.appUsersRepository = appUsersRepository;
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

    public String login(AppUsers appUsers) {
        try {
            // Step 1: Authenticate username + password FIRST
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            appUsers.getUsername(),
                            appUsers.getPassword()
                    )
            );

            if (!authentication.isAuthenticated()) {
                return "unsuccessful";
            }

            // Step 2: Fetch user from database
            AppUsers user = appUsersRepository.findByUsername(appUsers.getUsername());

            if (user == null) {
                return "unsuccessful";
            }

            // Step 3: Check role matches AFTER successful authentication
            if (!(user.getRole() == appUsers.getRole())) {
                return "unsuccessful";
            }
//            log.info(user.getRole().name());
//            log.info(appUsers.getRole().name());

            // Step 4: Generate token
            return jwtService.generateToken(user);

        } catch (BadCredentialsException e) {
            return "unsuccessful";
        }
    }
}
