package com.deepak.kiddo.dto;

import lombok.Data;

@Data
public class ListProductResponse {
    private String firstName;
    private String lastName;
    private String email;
    private String category;
    private double price;
}
