package com.example.service.impl;

import java.time.Instant;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.example.dto.ContactDto;
import com.example.dto.ProductDto;
import com.example.model.Contact;
import com.example.model.Metadata;
import com.example.model.Product;
import com.example.repository.ContactRepository;
import com.example.service.IContactService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {

	private final ContactRepository repo;
	
	@Override
	public String saveContactDetails(ContactDto dto) {
		Contact contact = repo.save(
				convertToContact(dto)
				);
		return contact != null ? "success": null;
	}	
	public Contact convertToContact(ContactDto dto) {
		Contact contact = new Contact();
		BeanUtils.copyProperties(dto, contact);
		//Metadata data = new Metadata();
		contact.setCreatedAt(Instant.now());
		contact.setCreatedBy(contact.getName());
		return contact;
	}
	
	

}
