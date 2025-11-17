package com.deepak.kiddo.dto;

import lombok.Data;

@Data
public class ListCustomersResponse {
    private String fullName;
    private String email;
    private String password;

}
