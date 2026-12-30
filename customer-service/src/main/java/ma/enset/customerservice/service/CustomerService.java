package ma.enset.customerservice.service;

import ma.enset.customerservice.entities.Customer;
import ma.enset.customerservice.repository.CustomerRepository;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }
    @McpTool(description = "Get all customers ")
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    @McpTool(description = "Find a customer by id ")
    public Customer findCustomerById(@McpToolParam(description = "The customer id ") Long id) {
        return customerRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Customer not found"));
    }
    @McpTool(description = "save a new customer ")

    public Customer saveCustomer(@McpToolParam(description = "The Customer to save (name,email)") Customer customer) {
        return customerRepository.save(customer);
    }

}
