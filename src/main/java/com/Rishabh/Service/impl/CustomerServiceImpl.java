package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Customer;
import com.Rishabh.Repository.CustomerRepo;
import com.Rishabh.Service.CustomerService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;

    @Override
    public Customer createCustomer(Customer customer) {
        return this.customerRepo.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) throws Exception {
        Customer updateCustomer = this.customerRepo.findById(id).orElseThrow(() -> new UserException("customer not found"));
         customer.setFullName(customer.getFullName());
         customer.setEmail(customer.getEmail());
         customer.setPhone(customer.getPhone());

         return this.customerRepo.save(updateCustomer);
    }

    @Override
    public void deleteCustomer(Long id) throws Exception {
        Customer updateCustomer = this.customerRepo.findById(id).orElseThrow(() -> new UserException("customer not found"));
         this.customerRepo.deleteById(updateCustomer.getId());
    }

    @Override
    public Customer getCustomer(Long id) throws Exception {
        return this.customerRepo.findById(id).orElseThrow(() -> new UserException("customer not found"));
    }

    @Override
    public List<Customer> getAllCustomer() throws Exception {
        return this.customerRepo.findAll();
    }

    @Override
    public List<Customer> searchCustomer(String keyword) throws Exception {
        return this.customerRepo.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword ,keyword);
    }
}
