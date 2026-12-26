package example.spring.rest.security.db.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import example.spring.rest.security.db.entity.AppUser;
import example.spring.rest.security.db.service.AppUserService;

@RestController
public class SpringSecurityRestDBController {
	
	@Autowired
	private AppUserService appUserService;
	@PostMapping("/doRegister")
	public void registerUser(@RequestBody AppUser appUser)
	{
		appUserService.doRegisterUser(appUser);
	}
@GetMapping("/doGreet")
		public String getGreeting()
		{
			return "Welcome to Spring Security";
		}
@GetMapping("/doRegular")
public String getRegular()
{
	return "Regular user is doing regular task";
}
@GetMapping("/doAdmin")
public String getAdmin()
{
	return "Admin user is doing admin task";
}
	}

