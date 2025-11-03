package volosha.weather.exampleWeather.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import volosha.weather.exampleWeather.entity.WeatherResponse;

@Service
@RequiredArgsConstructor

public class WeatherService {

    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    public WeatherResponse getWeather(String city) {

        String url = String.format("https://api.weatherapi.com/v1/current.json?q=%s&lang=ru&key=%s", city, apiKey);
        return restTemplate.getForObject(url, WeatherResponse.class);
    }
}
