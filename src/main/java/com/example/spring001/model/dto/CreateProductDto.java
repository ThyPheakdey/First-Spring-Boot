package com.example.spring001.model.dto;

import java.sql.Date;

public record CreateProductDto(
        String productName,
        String description,
        String thumbnail,
        Date expireDate
) { }
