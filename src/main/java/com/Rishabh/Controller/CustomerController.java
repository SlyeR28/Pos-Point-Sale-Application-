package com.Rishabh.Controller;

import com.Rishabh.Entity.Customer;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customer")
public class CustomerController {

    private  final CustomerService customerService;

    @PostMapping("/add")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer){
        Customer customer1 = this.customerService.createCustomer(customer);
        return ResponseEntity.ok(customer1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@RequestBody Customer customer,
                                                   @PathVariable Long id) throws Exception {
        Customer customer1 = this.customerService.updateCustomer(id, customer);
        return ResponseEntity.ok(customer1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCustomer(@PathVariable Long id) throws Exception {
       ApiResponse response = new ApiResponse();
       response.setMessage("customer deleted successfully");
        this.customerService.deleteCustomer(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) throws Exception {
        Customer customer1 = this.customerService.getCustomer(id);
        return ResponseEntity.ok(customer1);
    }

    @GetMapping("/")
    public ResponseEntity<List<Customer>> getAllCustomer() throws Exception {
        List<Customer> allCustomer = this.customerService.getAllCustomer();
        return ResponseEntity.ok(allCustomer);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Customer>> getCustomerByStringKeyword(@RequestParam String q) throws Exception {
        List<Customer> allCustomer = this.customerService.searchCustomer(q);
        return ResponseEntity.ok(allCustomer);
    }


}

