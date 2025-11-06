package in.nareshit.ankit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netflix.discovery.converters.Auto;

import in.nareshit.ankit.client.FlipKartClient;

@RestController
public class FlipKartDeliveryController {
    @Autowired  
	private FlipKartClient  flipKartClient; 
    
  
	
	@GetMapping("/sevices")
	  public String flipkartDelSevice() {
		return "Delivery Services"  + flipKartClient.flipKartDeliveryService();
	  }
	


}
