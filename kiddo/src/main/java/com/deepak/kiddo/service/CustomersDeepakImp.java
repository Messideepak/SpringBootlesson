package com.deepak.kiddo.service;

import com.deepak.kiddo.core.dto.ApiResponse;
import com.deepak.kiddo.core.dto.PaginationDto;
import com.deepak.kiddo.dto.ListCustomersResponse;
import com.deepak.kiddo.dto.ListProductResponse;
import com.deepak.kiddo.dto.RequestCustomers;
import com.deepak.kiddo.dto.RequestProduct;
import com.deepak.kiddo.entity.Customers;
import com.deepak.kiddo.entity.Product;
import com.deepak.kiddo.exception.DuplicateException;
import com.deepak.kiddo.mapper.CustomerMapper;
import com.deepak.kiddo.repo.CustomerRepo;
import jakarta.transaction.Transactional;
        import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomersDeepakImp implements CustomersDeepak {

    private static final Logger logger= LoggerFactory.getLogger(CustomersDeepakImp.class);
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private CustomerMapper customerMapper;
    @Override
    @Transactional
    public void saveCustomer(RequestCustomers requestCustomers){

        boolean existsByEmail=customerRepo.existsByEmail(requestCustomers.getEmail());
        if(existsByEmail){
            logger.error("Failed to save user due to email already exist");
            throw new DuplicateException("user of this email aleardy exists");
        }
        Customers customers=customerMapper.createUser(requestCustomers);
        customerRepo.save(customers);

    }


    @Override
    public ResponseEntity<ApiResponse<?>>listCustomers(PaginationDto paginationDto) {
        Pageable pageable= PageRequest.of(paginationDto.getPage(), paginationDto.getSize(), Sort.by(Sort.Direction.DESC,"id"));
        Page<Customers>customers;
        if (paginationDto.getKeyword()!=null&&!paginationDto.getKeyword().trim().isEmpty()){
            customers=customerRepo.searchUsers(paginationDto.getKeyword().trim(),pageable);
        }
        else {
            customers=customerRepo.findAll(pageable);

        }
        List<ListCustomersResponse>listCustomersResponse=new ArrayList<>();
        for (Customers customer:customers){
            ListCustomersResponse listCustomersResponse1=new ListCustomersResponse();
            listCustomersResponse1.setEmail(customer.getEmail());
            listCustomersResponse1.setFullName(customer.getFullName());
            listCustomersResponse1.setPassword(customer.getPassword());
            listCustomersResponse.add(listCustomersResponse1);



        }
        ApiResponse<?>apiResponse=new ApiResponse(true,"userlisted sucessfully",200, LocalDateTime.now(),listCustomersResponse);
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @Override
    public ResponseEntity<ApiResponse<?>> deleteCustomers(Integer id) {
        return null;
    }


    public ResponseEntity<ApiResponse<?>>deleteUser(Integer id)
    {
        Optional<Customers> customers = customerRepo.findById(id);
        if (customers.isEmpty())
        {
            throw new RuntimeException("User not found with id:"+id);
        }
        Customers customers1=customers.get();
        customers1.setDeleted(true);
        customerRepo.save(customers1);
        ApiResponse<?>response = new ApiResponse<>(true,"user deleted successfully",200, LocalDateTime.now(),customers1);
        return ResponseEntity.ok(response);
    }

}
