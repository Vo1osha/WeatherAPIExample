package volosha.weather.exampleWeather.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import volosha.weather.exampleWeather.entity.WeatherResponse;
import volosha.weather.exampleWeather.service.WeatherService;

@RestController
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/weather/{city}")
        public WeatherResponse getWeather (@PathVariable String city){
            return weatherService.getWeather(city);

        }

}
