package example.spring.rest.security.db.model;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import example.spring.rest.security.db.entity.AppUser;

public class AppUserDetails implements UserDetails {
private AppUser loadedUser;


	public AppUserDetails(AppUser loadedUser) {
	super();
	this.loadedUser = loadedUser;
}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		String currentRole = loadedUser.getRole();
		if (currentRole == null || currentRole.isEmpty()) {
			currentRole = "USER";
		}
		if (!currentRole.startsWith("ROLE_")) {
			currentRole = "ROLE_" + currentRole;
		}
		SimpleGrantedAuthority authority = new SimpleGrantedAuthority(currentRole);
	return	Collections.singleton(authority);
		
	}

	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return loadedUser.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return loadedUser.getUserName();
	}

}
