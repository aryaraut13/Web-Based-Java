package example.spring.security.db.jwt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import example.spring.security.db.jwt.entity.AppUser;


public interface AppUserRepository extends JpaRepository<AppUser, Integer>{
    AppUser findByUserName(String userName);
}