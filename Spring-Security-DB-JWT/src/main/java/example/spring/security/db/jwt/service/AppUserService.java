package example.spring.security.db.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import example.spring.security.db.jwt.entity.AppUser;
import example.spring.security.db.jwt.repo.AppUserRepository;

@Service
public class AppUserService {
    @Autowired
    private AppUserRepository appUserRepo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public AppUser registerUser(AppUser newUser){
        newUser.setPassword(encoder.encode(newUser.getPassword()));
        return appUserRepo.save(newUser);
    }
}
