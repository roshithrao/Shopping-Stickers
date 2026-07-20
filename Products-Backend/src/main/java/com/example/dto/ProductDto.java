package com.example.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

//
//ModelMapper, MapStruct
//Reduces N/W Traffic, Encapsulates Serialization,
//Decouples layers from presentation without having to change the data access layer

@Getter
@Setter
public class ProductDto {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer popularity;
    private String imageUrl;
    private Instant createdAt;

}