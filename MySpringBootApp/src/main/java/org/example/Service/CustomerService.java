package org.example.Service;

import org.example.DTO.*;
import org.example.Entity.Customer;
import org.example.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;
    public void updateCustomerInfo(String customerId, CustomerDTO customerDTO) {
        Customer customer = customerRepository.findById(customerId).orElse(new Customer());
        customer.setCustomerId(customerDTO.getCustomerId());
        if(customerDTO.getName() != null){
            customer.setFirstName(customerDTO.getName().getFirstName());
            customer.setLastName(customerDTO.getName().getLastName());
        }
        if(customerDTO.getAddress() != null){
            customer.setStreet(customerDTO.getAddress().getStreet());
            customer.setCity(customerDTO.getAddress().getCity());
            customer.setState(customerDTO.getAddress().getState());
            customer.setZipCode(customerDTO.getAddress().getZipCode());
        }
        if(customerDTO.getEmployment() != null) {
            customer.setCompanyName(customerDTO.getEmployment().getCompanyName());
            customer.setDesignation(customerDTO.getEmployment().getDesignation());
        }
        customerRepository.save(customer);
    }

    public CustomerDTO getCustomerDetails(String customerId) {
      Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("customer id not found"));
      return mapTodto(customer);
    }
    public CustomerDTO mapTodto(Customer customer){
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId(customer.getCustomerId());
        if(customer.getFirstName() != null){
            customerDTO.setName(new NameDTO());
            customerDTO.getName().setFirstName(customer.getFirstName());
            customerDTO.getName().setLastName(customer.getLastName());
        }
        if(customer.getStreet() != null){
            customerDTO.setAddress(new AdressDTO());
            customerDTO.getAddress().setStreet(customer.getStreet());
            customerDTO.getAddress().setState(customer.getState());
            customerDTO.getAddress().setCity(customer.getCity());
            customerDTO.getAddress().setZipCode(customer.getZipCode());
        }
        if(customer.getCompanyName() != null){
            customerDTO.setEmployment(new EmploymentDTO());
            customerDTO.getEmployment().setCompanyName(customer.getCompanyName());
            customerDTO.getEmployment().setDesignation(customer.getDesignation());
        }
   return customerDTO;
    }

    public MissingFieldResponse getMissingDetails(String customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer is not found"));
        List<String> list = new ArrayList<>();
        if(customer.getFirstName() == null || customer.getLastName() == null){
            list.add("NAME");
        }
        if(customer.getStreet() == null || customer.getState() == null
    || customer.getCity() == null || customer.getZipCode() == null){
            list.add("ADDRESS");
        }
        if(customer.getCompanyName() == null || customer.getDesignation() == null){
            list.add("EMPLOYEMENT");
        }

        return new MissingFieldResponse(customerId,list);

    }
}
