package org.officina.web.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.officina.web.model.entity.Car;
import org.officina.web.service.CarService;

import java.sql.Timestamp;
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
    @Path("/date")
    @Produces(MediaType.APPLICATION_JSON)
    public Car getCarByDate(@QueryParam("arrive") Timestamp arrive, @QueryParam("withdraw") Timestamp withdraw) {
        return carService.getByDate(arrive, withdraw);
    }

    @GET
    @Path("/state")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Car> getCarByState(@QueryParam("state") String state) {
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
    @Path("/update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Car updateCar(Car car) {
        return carService.updateCar(car);
    }
}