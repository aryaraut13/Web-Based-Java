package example.spring.security.db.jwt.bean;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import example.spring.security.db.jwt.entity.AppUser;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class AppUserDetails implements UserDetails {
    private AppUser currentUser;

    public AppUserDetails(AppUser currentUser) {
        this.currentUser = currentUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        GrantedAuthority authority =
                new SimpleGrantedAuthority(currentUser.getRole());
        return Collections.singleton(authority);
    }

    @Override
    public @Nullable String getPassword() {
        return currentUser.getPassword();
    }

    @Override
    public String getUsername() {
        return currentUser.getUserName();
    }
}
