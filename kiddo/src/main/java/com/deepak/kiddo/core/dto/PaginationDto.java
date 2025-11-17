package com.deepak.kiddo.core.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaginationDto {
    @NotBlank(message="should not be blank")
    @Min(value=0)@NotNull(message="hhhhhhh")
    private int page;
    @Min(value=0)@NotNull(message="hhhhhhh")
    private int size;
    private String keyword;

}
