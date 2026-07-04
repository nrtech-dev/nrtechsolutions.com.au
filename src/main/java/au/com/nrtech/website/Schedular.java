package au.com.nrtech.website;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class Schedular {
	private final RestTemplate restTemplate;

    public Schedular(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Scheduled(fixedRate = 10000) // Runs every 5 seconds
    public void callLocalApi() {
        String url = "https://www.nrtechsolutions.com.au/health"; // Replace with your actual endpoint
        try {
            String response = restTemplate.getForObject(url, String.class);
            System.out.println("API call successful: " + response);
        } catch (Exception e) {
            System.err.println("Error calling local API: " + e.getMessage());
        }
    }

}
