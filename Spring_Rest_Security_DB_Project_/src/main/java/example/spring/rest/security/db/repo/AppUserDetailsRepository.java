package example.spring.rest.security.db.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import example.spring.rest.security.db.entity.AppUser;

public interface AppUserDetailsRepository extends JpaRepository<AppUser, Integer>{
  AppUser findByUserName(String userName);
}
