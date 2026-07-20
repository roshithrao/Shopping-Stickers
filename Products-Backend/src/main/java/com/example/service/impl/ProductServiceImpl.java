package com.example.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.example.dto.ProductDto;
import com.example.model.Product;
import com.example.repository.ProductRepository;
import com.example.service.IProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

	private final ProductRepository repo;
	
	@Override
	public List<ProductDto> getProducts() {
		// TODO Auto-generated method stub
		return repo.findAll().stream().map(this::convertToProductDto)
				.collect(Collectors.toList());
	}
	
	public ProductDto convertToProductDto(Product product) {
		ProductDto dto = new ProductDto();
		BeanUtils.copyProperties(product, dto);
		return dto;
	}

}
