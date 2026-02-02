package com.example.backend.common.model;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

@Data
public class PageRequest {
    @Min(1)
    private int page = 1;

    @Min(1)
    @Max(200)
    private int size = 10;

    private String sortBy;
    private String order;
}
