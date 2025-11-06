package in.nareshit.ankit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FlipKartDeliveryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlipKartDeliveryServiceApplication.class, args);
	}

}
