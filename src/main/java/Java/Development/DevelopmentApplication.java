package Java.Development;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DevelopmentApplication {

	public static void main(String[] args) {
		System.out.println("Hello");
		SpringApplication.run(DevelopmentApplication.class, args);
	}

}
