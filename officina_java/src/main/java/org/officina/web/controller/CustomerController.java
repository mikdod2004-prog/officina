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
        return customerService.getByName("", "");
    }

    @GET
    @Path("/search")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Customer> getCustomerByName(
            @QueryParam("firstName") String firstName,
            @QueryParam("lastName") String lastName) {
        return customerService.getByName(firstName, lastName);
    }

    @POST
    @Path("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Customer createCustomer(Customer customer) {
        return customerService.createCustomer(customer);
    }

    @PUT
    @Path("/modify")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Customer modifyCustomer(Customer customer) {
        return customerService.ModifyCustomer(customer);
    }
}