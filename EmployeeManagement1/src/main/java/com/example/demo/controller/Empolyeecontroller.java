package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeserviceException;
import com.example.demo.service.Empolyeeservice;


@RestController
public class Empolyeecontroller {
	
	@Autowired
	Empolyeeservice ee;
	
	@PostMapping("hemant")
	public ResponseEntity addempoyee(@RequestBody Employee emp)
	{
		
		try
		{
			ee.save(emp);
		}
		catch(EmployeeserviceException e)
		{
			return new ResponseEntity(e.getMessage(),HttpStatus.CONFLICT);
			
		}
		return new ResponseEntity(HttpStatus.CREATED);
		
	}

}
