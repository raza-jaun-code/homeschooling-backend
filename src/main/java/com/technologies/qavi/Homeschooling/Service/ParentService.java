package com.technologies.qavi.Homeschooling.Service;

import com.technologies.qavi.Homeschooling.Models.AppUsers;
import com.technologies.qavi.Homeschooling.Models.Parent;
import com.technologies.qavi.Homeschooling.Repository.ParentRepository;
import org.springframework.stereotype.Service;

@Service
public class ParentService {

    private final ParentRepository parentRepository;

    public ParentService(ParentRepository parentRepository) {
        this.parentRepository = parentRepository;
    }

    public void register(AppUsers appUsers){
        Parent parent = new Parent();
        parent.setAppUsers(appUsers);
        parentRepository.save(parent);
    }

}
