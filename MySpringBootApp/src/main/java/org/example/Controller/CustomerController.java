package org.example.Controller;


import org.example.DTO.CustomerDTO;
import org.example.DTO.MissingFieldResponse;
import org.example.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @GetMapping("/{customerId}/missingfield")
    public ResponseEntity<MissingFieldResponse> getMissingField(@PathVariable String customerId){
      return ResponseEntity.ok(customerService.getMissingDetails(customerId));
    }
    @GetMapping("/{customerId}")
    public ResponseEntity<?> getCustomerDetails(@PathVariable String customerId){
        try {
            CustomerDTO customerDTO = customerService.getCustomerDetails(customerId);
            return ResponseEntity.ok(customerDTO);
        } catch (RuntimeException ex) {
            Map<String, Object> error = new HashMap<>();
            error.put("timestamp", LocalDateTime.now());
            error.put("status", HttpStatus.NOT_FOUND.value());
            error.put("error", "Customer Not Found");
            error.put("message", ex.getMessage());
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        } catch (Exception ex) {
            Map<String, Object> error = new HashMap<>();
            error.put("timestamp", LocalDateTime.now());
            error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
            error.put("error", "Internal Server Error");
            error.put("message", ex.getMessage());
            return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/{customerId}")
    public ResponseEntity<String> updateCustomer(@PathVariable String customerId, @RequestBody CustomerDTO customerDTO){
        customerService.updateCustomerInfo(customerId,customerDTO);
        return ResponseEntity.ok("customer details updated successfully");

    }
}
