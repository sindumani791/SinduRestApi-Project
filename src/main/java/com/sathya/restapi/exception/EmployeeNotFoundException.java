package com.sathya.restapi.exception;

public class EmployeeNotFoundException extends RuntimeException{
	public EmployeeNotFoundException(String message)
	{
		super(message);
	}

}
