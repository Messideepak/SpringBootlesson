package com.deepak.kiddo.service;

import com.deepak.kiddo.core.dto.ApiResponse;
import com.deepak.kiddo.core.dto.PaginationDto;
import com.deepak.kiddo.dto.RequestCustomers;
import org.springframework.http.ResponseEntity;

public interface CustomersDeepak {
     void saveCustomer(RequestCustomers  requestCustomers );
    ResponseEntity<ApiResponse<?>>listCustomers(PaginationDto paginationDto);
    ResponseEntity<ApiResponse<?>>deleteCustomers(Integer id);

}
