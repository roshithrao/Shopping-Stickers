package com.example.service;

import java.util.List;

import com.example.dto.ProductDto;
import com.example.model.Product;

public interface IProductService {

	List<ProductDto> getProducts();
}
