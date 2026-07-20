package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ProductDto;
import com.example.model.Product;
import com.example.service.IProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductsController {
	
	private final IProductService service;
	
//	@Autowired //optional if a class has single constructor
//	public ProductsController(ProductRepository repo) {
//		super();
//		this.repo = repo;
//	}

	@GetMapping
	public List<ProductDto> getProducts() throws InterruptedException {
		Thread.sleep(2000);
		return service.getProducts();	
	}
	

}
