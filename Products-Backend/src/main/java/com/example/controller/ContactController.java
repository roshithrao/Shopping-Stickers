package com.example.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ContactDto;
import com.example.service.impl.ContactServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/contacts")
@RequiredArgsConstructor
public class ContactController {
	
	private final ContactServiceImpl service;
	
	@PostMapping
	public String saveContactDetails(@RequestBody 
			ContactDto dto) throws InterruptedException {
	  Thread.sleep(5000);
	  return service.saveContactDetails(dto);
	}
	

}
