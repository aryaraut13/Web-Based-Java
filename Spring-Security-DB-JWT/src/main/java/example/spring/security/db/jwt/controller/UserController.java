package example.spring.security.db.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import example.spring.security.db.jwt.bean.User;
import example.spring.security.db.jwt.entity.AppUser;
import example.spring.security.db.jwt.service.AppUserService;
import example.spring.security.db.jwt.service.JwtService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private AuthenticationManager authManager;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private AppUserService appUserService;
	
	@PostMapping("/doAuthenticate")
	public String doAuthenticateUser(@RequestBody User currentUser) {
		System.out.println(currentUser);
		Authentication authentication = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						currentUser.getUserName(), 
						currentUser.getPassword()
						));
		if(authentication.isAuthenticated())
			return jwtService.generateToken(currentUser.getUserName());
		else
			return null;
	}
	
	@PostMapping("/doRegister")
	public AppUser doRegisterUser(@RequestBody AppUser newUser) {
		return appUserService.registerUser(newUser);
	}
}
