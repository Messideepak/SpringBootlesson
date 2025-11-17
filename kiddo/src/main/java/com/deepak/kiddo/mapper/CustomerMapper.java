package com.deepak.kiddo.mapper;

import com.deepak.kiddo.dto.RequestCustomers;
import com.deepak.kiddo.entity.Customers;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,componentModel = MappingConstants.ComponentModel.SPRING)
public class CustomerMapper {
        public Customers createUser(RequestCustomers requestCustomers)
        {
            Customers customers = new Customers();
            customers.setFullName(requestCustomers.getFullName());
            customers.setEmail(requestCustomers.getEmail());
            customers.setPassword(requestCustomers.getPassword());
            return customers;

    }
}
