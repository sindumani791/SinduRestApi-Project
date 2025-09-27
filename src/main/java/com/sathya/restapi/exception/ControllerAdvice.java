package com.sathya.restapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.models.APIErrorResponse;

@RestControllerAdvice 

public class ControllerAdvice {
	
	//EmployeeNotFoundException
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDataTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .header("Info", "The Employee Not Found")
							 .body(apiErrorResponse);
	}
	
	//IllegalDeptArgumentException
	
	@ExceptionHandler(IllegalDeptArgumentException.class)
	public ResponseEntity<APIErrorResponse> deptArgument(IllegalDeptArgumentException ex)
	{
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDataTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("Info", "The Employee Not Found")
							 .body(apiErrorResponse);
	}
	
	//MethodAgrumentNotValidException
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> argumentNotValid(MethodArgumentNotValidException ex)
	{
		Map<String,String>errors=new HashMap<>();
		
		
		//Collect Field Error
		ex.getBindingResult()
		  .getAllErrors()
		  .forEach(error->{
			  String message=error.getDefaultMessage();
			  String fieldName=((FieldError)error).getField();
			  errors.put(fieldName, message);
		  });
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("Info", "The Argument Not Valid")
							 .body(errors);
	}
	

}
