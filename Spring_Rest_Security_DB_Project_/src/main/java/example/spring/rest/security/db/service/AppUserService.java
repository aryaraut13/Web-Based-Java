package example.spring.rest.security.db.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

import example.spring.rest.security.db.entity.AppUser;
import example.spring.rest.security.db.repo.AppUserRepository;

@Service
public class AppUserService {

    @Autowired
    private AppUserRepository appUserRepo;
@Autowired
private BcryptPassword4jPasswordEncoder passwordEncoder;
    public void doRegisterUser(AppUser appUser)
    {
    	String encodedPassword = passwordEncoder.encode(appUser.getPassword());
    	appUser.setPassword(encodedPassword);
        appUserRepo.save(appUser);
    }
}