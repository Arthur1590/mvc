package web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import web.Service.CarService;
import web.model.Car;

import java.util.List;

@Controller
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String printCars(@RequestParam(name = "count", required = false) String count,
                            Model model) {
        List<Car> cars = (count == null)
                ? carService.getAllCars()
                : carService.getCars(parseCount(count));

        model.addAttribute("cars", cars);
        return "cars";
    }

    private int parseCount(String value) {
        int result;
        try {
            result = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "count должен быть целым неотрицательным числом");
        }
        if (result < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "count не может быть отрицательным");
        }
        return result;
    }
}