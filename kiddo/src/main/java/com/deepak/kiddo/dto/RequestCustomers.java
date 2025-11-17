package com.deepak.kiddo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
public class RequestCustomers {
    @NotNull(message="Name should not be blank")
    private String fullName;
    @Email(message="Email should not be repeated")
    private String email;

    private String password;

}
