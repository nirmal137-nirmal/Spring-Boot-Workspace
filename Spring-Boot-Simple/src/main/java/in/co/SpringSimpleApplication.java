package in.co;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSimpleApplication {
	
	public static void main(String[] args) {
		
		SpringApplication.run(SpringSimpleApplication.class, args);
		
		System.out.println("Spring boot Application Started Successfully ");
	}
	
	

}
