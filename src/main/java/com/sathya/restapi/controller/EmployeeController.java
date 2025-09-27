
package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	
	
	//@GetMapping("/greet")
	public String greeting()
	{
		return "Welcome to REST APIs...";
	}
	
	
	@PostMapping("/save")
	public ResponseEntity<Employee>saveEmployee(@RequestBody @Valid Employee employee)
	{
		Employee savedEmployee=employeeService.SaveEmployeeData(employee);
		return ResponseEntity.status(HttpStatus.CREATED)
				              .header("info", "data saved successfully")
				              .body(savedEmployee);
	}
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getEmployee()
	{
		List<Employee> employees=employeeService.getAllEmployee();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data retrived successfully...")
							 .body(employees);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeId(@PathVariable Integer id) {
	    Employee employee = employeeService.getEmployeeById(id);
	    return ResponseEntity.ok(employee);
	}
	
	
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id)
    {
    	employeeService.deleteEmployeeById(id);
    	return ResponseEntity.noContent().build();
    }
    

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id,@RequestBody Employee updateEmployeeDetails)
    {
    	Employee employee=employeeService.updateEmployeeById(id,updateEmployeeDetails);
    	return ResponseEntity.status(HttpStatus.OK)
    						 .header("info", "The data is updated successfully..")
    						 .body(employee);
    }
    
    
    @PatchMapping("/{id}")
    public ResponseEntity<Employee> patchEmployee(@PathVariable Integer id,@RequestBody Map<String,Object> partialEmployee) {

        Employee updatedEmployee = employeeService.patchEmployeeById(id, partialEmployee);

        return ResponseEntity.status(HttpStatus.OK)
                              .header("info", "The data is partially updated successfully..")
                              .body(updatedEmployee);
    }
    
    
    @PostMapping("/bulk")
    public ResponseEntity<List<Employee>> saveAllEployee(@RequestBody List<Employee>employee)
    {
    	List<Employee> employees=employeeService.saveEmployeeDate(employee);
    	return ResponseEntity.status(HttpStatus.CREATED)
    						 .header("info", "Data saved Successfully")
    						 .body(employees);
    }
    
    
    @GetMapping("/count")
    public ResponseEntity<Long> getEmployeeCount()
    {
    	long count=employeeService.getCount();
    	return ResponseEntity.status(HttpStatus.OK)
    						 .header("Info","Get all data")
    						 .body(count);
    }
    
    
    @DeleteMapping("/deleteall")
    public ResponseEntity<Void> deleteAllEmployee()
    {
    	employeeService.deleteEmployeeData();
    	return ResponseEntity.noContent().build();
    } 
 
	
}
 