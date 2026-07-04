package au.com.nrtech.website;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
//	@GetMapping("/")
//	public String home() {
//		return "Welcome to NR Tech Solutions Pty Ltd";
//	}
	
	@GetMapping("/health")
	public String home() {
		return "success";
	}

}
