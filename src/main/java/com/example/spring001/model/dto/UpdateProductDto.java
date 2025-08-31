package com.example.spring001.model.dto;
import java.sql.Date;

public record UpdateProductDto(
        String productName,
        String description,
        String thumbnail,
        Date createdDate,
        Date expireDate
) {
}
