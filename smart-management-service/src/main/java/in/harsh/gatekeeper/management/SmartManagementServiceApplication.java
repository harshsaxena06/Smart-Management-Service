package in.harsh.gatekeeper.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class SmartManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartManagementServiceApplication.class, args);
		System.out.println("Hello from Console");
	}

}
