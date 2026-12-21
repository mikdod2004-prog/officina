package org.officina.web.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.officina.web.model.entity.Car;
import org.officina.web.model.entity.State;
import org.officina.web.repository.CarRepository;
import org.officina.web.repository.CustomerRepository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class CarService {
    final CarRepository carRepository;
    final CustomerRepository customerRepository;

    public CarService(CarRepository carRepository, CustomerRepository customerRepository) {
        this.carRepository = carRepository;
        this.customerRepository = customerRepository;
    }
    @Transactional
    public List<Car> getAll() {
        return carRepository.listAll();
    }

    @Transactional
    public Response getForCsv() {
        StringBuilder csv = new StringBuilder("Customer,Plate,State,Arrive,StartCheck,endCheck\n");
        List<Car> cars = carRepository.listAll();
        if (cars != null) {
            for (Car car : cars) {
            String customerName = (car.getCustomer() != null)
                    ? car.getCustomer().getFirstName() + " " + car.getCustomer().getLastName()
                    : "";

            csv.append(customerName).append(",")
                    .append(car.getPlate()).append(",")
                    .append(car.getState()).append(",")
                    .append(car.getArrive()).append(",")
                    .append(car.getStartCheck()).append(",")
                    .append(car.getEndCheck()).append(",")
                    .append(car.getWithdraw()).append("\n");
        }
        }
        return Response.ok(csv.toString())
                .header("Content-Disposition", "attachment; filename=\"cars.csv\"")
                .build();
    }
    @Transactional
    public Car getByPlate(String plate) {
        return carRepository.getByPlate(plate);
    }

    @Transactional
    public Car getByDate(LocalDateTime arrive) {
        return carRepository.getByDate(arrive).stream().findFirst().orElse(null);
    }

    @Transactional
    public List<Car> getByState(State state) {
        return carRepository.getByState(state);
    }

    @Transactional
    public Car existsByPlate(String plate) {
        return carRepository.existsByPlate(plate) ? carRepository.getByPlate(plate) : null;
    }

    @Transactional
    public Car createCar(Car car) {
        Car carSave = null;
        if (car.getPlate() != null) {
            carSave = Car.builder()
                    .plate(car.getPlate())
                    .customer(car.getCustomer())
                    .state(car.getState())
                    .build();


        }
        carRepository.persist(carSave);
        return carSave;
    }
    @Transactional
    public Car updateCar(Car car) {
        Car existingCar = carRepository.getByPlate(car.getPlate());
        if (existingCar != null) {
            existingCar.setState(car.getState());
            existingCar.setStartCheck(car.getStartCheck());
            existingCar.setEndCheck(car.getEndCheck());
            existingCar.setWithdraw(car.getWithdraw());
            return existingCar;
        }
        Car carSave = Car.builder()
                .plate(car.getPlate())
                .customer(car.getCustomer())
                .state(car.getState())
                .startCheck(car.getStartCheck())
                .endCheck(car.getEndCheck())
                .withdraw(car.getWithdraw())
                .build();

        carRepository.persist(carSave);
        return carSave;
    }
    @Transactional
    public Car modifyCar(Car car) {
        Car existingCar = carRepository.getByPlate(car.getPlate());
        if (existingCar != null) {
            existingCar.setPlate(car.getPlate());
            existingCar.setCustomer(car.getCustomer());
            existingCar.setArrive(car.getArrive());
            existingCar.setState(car.getState());
            existingCar.setStartCheck(car.getStartCheck());
            existingCar.setEndCheck(car.getEndCheck());
            existingCar.setWithdraw(car.getWithdraw());

        }
        Car carSave = Car.builder()
                .plate(car.getPlate())
                .customer(car.getCustomer())
                .arrive(car.getArrive())
                .state(car.getState())
                .startCheck(car.getStartCheck())
                .endCheck(car.getEndCheck())
                .withdraw(car.getWithdraw())
                .build();

        carRepository.persist(carSave);
        return carSave;
    }

}
