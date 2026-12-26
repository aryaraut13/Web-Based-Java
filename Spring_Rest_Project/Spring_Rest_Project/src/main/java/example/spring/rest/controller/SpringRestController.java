package example.spring.rest.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import example.spring.rest.model.Greeting;
@RestController
public class SpringRestController {
   @GetMapping("/say-welcome")
   public  String sayWelcome()
   {
	   return"Welcome to Spring Rest";
   }
   @GetMapping("/say-hello")
   public  String sayHello()
   {
	   return"Spring Rest says Hello";
   }
   @GetMapping("/say-hi")
   public String sayHi()
   {
	   return"Spring Rest says Hi";
   }
 @GetMapping("/say-greeting")
 public Greeting sayGreeting()
 {
	 return new Greeting(101, "me", "all of you", "Merry Christmas");
 }
 @GetMapping("/say-greetings")
 public List<Greeting> sayGreetings()
 {
	return List.of(
			new Greeting(101, "me", "all of you", "Merry Christmas"),
			new Greeting(101, "me", "all of you", "Happy New Year")
			
			);
			
 }
}
