package shiroya.j20App_User;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class J20AppUserApplication {

	public static void main(String[] args) {

		SpringApplication.run(J20AppUserApplication.class, args);

		String secret = System.getenv("JWT_SECRET");

		System.out.println(
				"JWT_SECRET available: " +
						(secret != null && !secret.isBlank())
		);
	}

}
