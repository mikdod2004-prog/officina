package org.officina.web.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.officina.web.model.entity.Customer;
import org.officina.web.service.CustomerService;

import java.util.List;

@Path("/customer")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Customer> getAllCustomers() {
        return customerService.getAll();
    }

    @GET
    @Path("/search/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Customer getCustomerById(
            @PathParam("id") Long id) {
        return customerService.getById(id);
    }

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Customer createCustomer(Customer customer) {
        return customerService.createCustomer(customer);
    }

    @PUT
    @Path("/modify/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Customer modifyCustomer(@PathParam("id") int id, Customer customer) {
        customer.setId(id);
        return customerService.modifyCustomer(customer);
    }
}