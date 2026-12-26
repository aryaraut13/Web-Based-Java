package example.spring.security.db.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import example.spring.security.db.jwt.bean.AppUserDetails;
import example.spring.security.db.jwt.entity.AppUser;
import example.spring.security.db.jwt.repo.AppUserRepository;


@Service
public class AppUserDetailsService implements UserDetailsService {
    @Autowired
    private AppUserRepository appUserRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = appUserRepo.findByUserName(username);
        UserDetails userDetails = new AppUserDetails(appUser);
        return userDetails;
    }
}
