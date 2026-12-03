package com.example.demo.exception;

public class EmployeeserviceException  extends RuntimeException{
	
	private String message;

	public EmployeeserviceException(String message) {
		
		this.message = message;
	}
	
	
	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return message;
	}
	

}
