package example.spring.boot.comp;

import org.springframework.stereotype.Component;

@Component
public class MyComponent {
	public void doWork() {
		System.out.println("MyComponent works...");
	}
}
