package volosha.weather.exampleWeather.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.RestClientException;


@ControllerAdvice
public class ControllerException {

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<String> handleRestClientException(RestClientException ex) {
        String errorMessage = ex.getMessage(); // Получаем сообщение об ошибке
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

}
