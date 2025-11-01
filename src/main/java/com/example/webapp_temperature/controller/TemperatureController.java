package com.example.webapp_temperature.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TemperatureController {

    @GetMapping("/temperature")
    public String temperatureController(Model model, @RequestParam(required = false) String temperature){

        if (temperature != null) {
            try {
                Integer temperatureC = Integer.valueOf(temperature);
                model.addAttribute("temperatureC", temperatureC + "°C");

                Integer temperatureF = ((temperatureC * 9) / 5) + 32;
                model.addAttribute("temperatureF", temperatureF + "°F");

                Integer temperatureK = temperatureC + 273;
                model.addAttribute("temperatureK", temperatureK + "°K");

                model.addAttribute("valueNotNumber", false);
            } catch (NumberFormatException e) {
                model.addAttribute("valueNotNumber", true);
                model.addAttribute("temperatureC", "Il valore non è un intero");
            }
        } else {
            model.addAttribute("valueNotNumber", true);
            model.addAttribute("temperatureC", "Valore mancante");
        }

        return "temperature";
    }

}