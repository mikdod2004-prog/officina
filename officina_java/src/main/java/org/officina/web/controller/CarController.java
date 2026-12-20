package org.officina.web.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.officina.web.model.entity.Car;
import org.officina.web.model.entity.State;
import org.officina.web.service.CarService;

import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Path("/car")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Car> getAllCars() {
        return carService.getAll();
    }

    @GET
    @Path("/csv")
    @Produces("text/csv")
    public Response getCSV() {
        List<Car> cars = carService.getAll();
        StringBuilder csv = new StringBuilder("Customer,Plate,State,Arrive,StartCheck,endCheck,Withdraw\n");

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
        return Response.ok(csv.toString())
                .header("Content-Disposition", "attachment; filename=\"cars.csv\"")
                .build();
    }

    @GET
    @Path("/plate")
    @Produces(MediaType.APPLICATION_JSON)
    public Car getCarByPlate(@QueryParam("plate") String plate) {
        return carService.getByPlate(plate);
    }

    @GET
    @Path("/date/{arrive}")
    @Produces(MediaType.APPLICATION_JSON)
    public Car getCarByDate(@PathParam("arrive") LocalDateTime arrive) {
        return carService.getByDate(arrive);
    }

    @GET
    @Path("/state/{state}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Car> getCarByState(@PathParam("state") State state) {
        return carService.getByState(state);
    }

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Car createCar(Car car) {
        return carService.createCar(car);
    }

    @PUT
    @Path("/update/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Car updateCar(@PathParam("id") int id, Car car) {
        car.setId(id);
        return carService.updateCar(car);
    }
}