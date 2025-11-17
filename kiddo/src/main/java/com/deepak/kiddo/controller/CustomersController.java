package com.deepak.kiddo.controller;

import com.deepak.kiddo.core.dto.ApiResponse;
import com.deepak.kiddo.core.dto.PaginationDto;
import com.deepak.kiddo.dto.RequestCustomers;
import com.deepak.kiddo.service.CustomersDeepak;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")

public class CustomersController {

    private final CustomersDeepak customersService;

    public CustomersController(CustomersDeepak customersService) {
        this.customersService = customersService;
    }

    @PostMapping("/save")
    public ResponseEntity<?>saveCustomers(@RequestBody @Valid RequestCustomers  requestCustomers){
        customersService.saveCustomer(requestCustomers);
        return ResponseEntity.ok("Customer saved Successfully");
    }
    @PostMapping("/list")
    public ResponseEntity<?> getAllCustomers(@RequestBody @Valid PaginationDto paginationDto){
        return customersService.listCustomers(paginationDto);

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomers(@PathVariable("id") Integer id){
        return customersService.deleteCustomers(id);
    }

}
