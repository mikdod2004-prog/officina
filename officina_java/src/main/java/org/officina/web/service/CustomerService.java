package org.officina.web.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.officina.web.model.entity.Customer;
import org.officina.web.repository.CustomerRepository;

import java.util.List;

@ApplicationScoped
public class CustomerService {
    final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public List<Customer> getAll() {
        return customerRepository.getAll();
    }
    @Transactional
    public Customer getById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public Customer createCustomer(Customer customer) {
        Customer customerSave = Customer.builder()
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .build();
        customerRepository.persist(customerSave);
        return customerSave;
    }

    @Transactional
    public Customer modifyCustomer(Customer customer) {
        Customer existingCustomer = customerRepository.findById((long) customer.getId());
        if (existingCustomer != null) {
            existingCustomer.setFirstName(customer.getFirstName());
            existingCustomer.setLastName(customer.getLastName());
            return existingCustomer;
        }
        Customer customerSave = Customer.builder()
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .build();
        customerRepository.persist(customerSave);
        return customerSave;
    }

    @Transactional
    public List<Customer> getByName(String firstName, String lastName) {
        return customerRepository.getByName(firstName, lastName);
    }
}