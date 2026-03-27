package com.cultiv.weather;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*", maxAge = 3600)
public class WeatherController {

	/**
	 * Get weather data by city name
	 */
	@GetMapping("/getWeather")
    public ResponseEntity<?> getWeather(@RequestParam("city") String city) {
		try {
            String apiKey = "d7a1a243f4df6a7fac09ca7c05aaeecc";

            String apiUrl = "https://api.openweathermap.org/data/2.5/weather";

            String url = String.format("%s?q=%s&units=metric&appid=%s", apiUrl, city, apiKey);

            RestTemplate restTemplate = new RestTemplate();
            Weather weather = restTemplate.getForObject(url, Weather.class);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("weather", weather);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching weather: " + e.getMessage());
                    }});
        }
    }
}

