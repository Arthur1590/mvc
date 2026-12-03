package web.Service;

import org.springframework.stereotype.Service;
import web.model.Car;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = List.of(
            new Car("Toyota", "Camry", 1212),
            new Car("BMW", "BMW11", 1212122),
            new Car("BMW2", "BMW1121", 12122),
            new Car("BMW3", "BMW1212", 2012121219),
            new Car("BMW4", "BMW1212", 12312323)
    );

    @Override
    public List<Car> getAllCars() {
        return cars;
    }

    @Override
    public List<Car> getCars(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count err");
        }
        return cars.stream()
                .limit(count)
                .toList();
    }
}