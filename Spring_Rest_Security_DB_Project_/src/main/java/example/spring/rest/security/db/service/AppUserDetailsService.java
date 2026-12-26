package example.spring.rest.security.db.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import example.spring.rest.security.db.entity.AppUser;
import example.spring.rest.security.db.model.AppUserDetails;
import example.spring.rest.security.db.repo.AppUserDetailsRepository;
@Service
public class AppUserDetailsService  implements UserDetailsService{
	@Autowired
private AppUserDetailsRepository appUserRepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	AppUser loadedUser =	appUserRepo.findByUserName(username);
		if (loadedUser == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		return new AppUserDetails(loadedUser);
	}

}
