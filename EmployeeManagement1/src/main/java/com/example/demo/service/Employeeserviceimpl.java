package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeserviceException;
import com.example.demo.repo.EmployeeRepositery;
@Service
public class Employeeserviceimpl implements Empolyeeservice {

	
	@Autowired
EmployeeRepositery ee;	

	@Override
	public void save(Employee emp) {
		
		if(emp.getAddress().equals("Pune"))
		{
			throw new EmployeeserviceException("envalid city");
		}
		
		if(emp.getId()<100)
		{
			throw new EmployeeserviceException("invalid id");
		}
		
		if(ee.existsById(emp.getId()))
		{
			throw new EmployeeserviceException("alredy preset in table");
		}
		
	
		
		ee.save(emp);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		
	}

}
