package cl.duoc.app.service;

import cl.duoc.app.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    public List<Customer> getCustomers() {
        List<Customer> customerList = new ArrayList<>();
        Customer customer1 = new Customer(1, "8.537.746-2", "Poli 1");
        Customer customer2 = new Customer(2, "8.537.746-2", "Poli 2");
        Customer customer3 = new Customer(3, "8.537.746-2", "Poli 3");

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        return customerList;


    }

    public Customer getCustomer() {
        Customer customer1 = new Customer(1, "8.537.746-2", "Poli 1");
        return customer1;
    }

    public Customer getCustomerById(int id){
        if(id == 1){
            return new Customer(1, "8.537.746-2", "Poli");
        } else if (id == 2){
            return new Customer(2, "8.537.746-2", "Poli 2");
        } else {
            return null;
        }
    }
}
