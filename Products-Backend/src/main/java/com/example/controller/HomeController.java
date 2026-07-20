package com.example.controller;

import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dummy")
public class HomeController {
	//RequestParam, PathVariable
	//Headers, ResponseEntity	
	@GetMapping("/first")
	public String displayInfo
	(@RequestParam(name="clg") String name) {
		return "Request param given is"+name;
	}
	
	@GetMapping("/second/{clg}/{clg1}")
	public String displayInformation
	(@PathVariable(name="clg") 
			      String name,
			      @PathVariable(name="clg1") String name1) {
		return "Path variable given is"+name;
	}
	
	@GetMapping({"/second12/{source}/{destination}"})
	public String displayInformation1
	(@PathVariable(name="source") 
			      String name,
			      @PathVariable
			      (name="destination") 
	              String name1) {
		return "Path variable given "
				+ "is"+name+"and "+name1;
	}
	@GetMapping({"/second123/{source}/{destination}"})
	public String displayInformation1
	(@PathVariable Map<String,String> m) {
		return "Path variable given "
				+ "is"+m.get("source")+"and "
				+m.get("destination");
	}
	
	@GetMapping({"/second123"})
	public String displayHeaders
	(@RequestHeader HttpHeaders headers ) {
		return "Headers given :"+headers.get("User-Agent")
		+" "+headers.get("Accept");
	}
}
