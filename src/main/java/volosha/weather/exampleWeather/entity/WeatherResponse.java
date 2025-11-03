package volosha.weather.exampleWeather.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {

    @JsonProperty("location")
    private Location location;

    @JsonProperty("current")
    private Current current;

    @Data
    public static class Location {
        @JsonProperty("name")
        private String city;

        @JsonProperty("country")
        private String country;
    }

    @Data
    public static class Current {
        @JsonProperty("temp_c")
        private double temperature;

        @JsonProperty("condition")
        private Condition condition;

        @JsonProperty("wind_kph")
        private double windSpeed;

        @Data
        public static class Condition {
            @JsonProperty("text")
            private String conditionText;

            @JsonProperty("icon")
            private String icon;
        }
    }
}
