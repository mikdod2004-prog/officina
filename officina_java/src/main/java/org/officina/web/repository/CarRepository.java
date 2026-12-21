package org.officina.web.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.officina.web.model.entity.Car;
import org.officina.web.model.entity.Customer;
import org.officina.web.model.entity.State;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class CarRepository implements PanacheRepository<Car> {
    List<Car> getAll() {
        return listAll();
    }
    public Car getByPlate(String plate) {
        return find("plate", plate).firstResult();
    }
    public List<Car> getByDate(LocalDateTime arrive) {
        return find("arrive", arrive).list();
    }
    public List<Car> getByState(State state) {
        return find("state", state).list();
    }
    public boolean existsByPlate(String plate) {;
        return find("plate", plate).firstResult() != null;
    }
    public List<Car> getForCsv() {
        return find("select c from Car c where c.withdraw is null").list();
    }
}
