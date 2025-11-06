package in.nareshit.ankit.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="FlipKartServices")
public interface FlipKartClient {

	@GetMapping("/flipkart")
	public String flipKartDeliveryService();
	
	
}
