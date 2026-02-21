package TicketManager.API;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "TicketManager")
public class TicketManagerSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketManagerSystemApplication.class, args);
	}

}
