package in.railbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class RailbookApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(RailbookApplication.class, args);

		System.out.println("Application Type: "
				+ context.getClass().getName());

		System.out.println("Web Application Type: "
				+ context.getEnvironment()
				.getProperty("spring.main.web-application-type"));
	}
}