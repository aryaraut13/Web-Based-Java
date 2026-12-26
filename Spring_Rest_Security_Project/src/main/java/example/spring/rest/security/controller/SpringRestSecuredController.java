package example.spring.rest.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringRestSecuredController {

	@GetMapping("/doGreet")
	public String getGreeting()
	{
		return "Welcome to Spring Security";
	}
}
