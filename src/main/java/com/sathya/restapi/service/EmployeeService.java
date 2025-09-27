package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDeptArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;
@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;

	public Employee SaveEmployeeData(Employee employee) {
		
		// 1. Department validation
        String dept = employee.getDepartment();
        if (!(dept.equals("HR") || dept.equals("Developer") || dept.equals("Tester"))) {
            throw new IllegalDeptArgumentException("Dept is not valid");
        }
        
     

        // 2. Department first letter capital check
        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new IllegalDeptArgumentException("Dept must start with capital letter");
        }
         
        
        // 3. Salary rules
        double salary = employee.getSalary();

        // Bonus 10% if salary > 30,000
        if (salary > 30000) {
            salary += salary * 0.10;
        }

        // Deduct PF (5%)
        double pf = salary * 0.05;
        salary -= pf;

        // Deduct Tax (30%)
        double tax = salary * 0.30;
        salary -= tax;

        employee.setSalary(salary);
        
        
     // 4. Gender check (M / F)
        String gender = employee.getGender();
        if (!(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female"))) {
            throw new RuntimeException("Gender must be M or F");
        }
        employee.setGender(gender.toUpperCase());
		return employeeRepository.save(employee);
		
	}
	
	

	public List<Employee> getAllEmployee() {
		List<Employee> employees=employeeRepository.findAll();
		return employees;
	}
	
	

	public Employee getEmployeeById(int id) {
	    Optional<Employee> optionalEmployee = employeeRepository.findById(id);
	    return optionalEmployee.orElseThrow(() -> 
	        new EmployeeNotFoundException("Employee with id " + id + " not available"));
	}
	
	

	public void deleteEmployeeById(Integer id) 
	{
		if(employeeRepository.existsById(id))
		{
			employeeRepository.deleteById(id);
		}
		else 
		{
			throw new EmployeeNotFoundException("The Employee"+id+"is not present");
		}
		
	}
	
	

	public Employee updateEmployeeById(Integer id, Employee updateEmployeeDetails) {
		
		//Get the data based on id
		Optional<Employee> optionalEmployee=employeeRepository.findById(id);
		Employee existingEmployee=optionalEmployee.orElseThrow(()->new EmployeeNotFoundException("The Employee is not found"+id));
		
		//Update the employee data
		existingEmployee.setName(updateEmployeeDetails.getName());
		existingEmployee.setGender(updateEmployeeDetails.getGender());
		existingEmployee.setSalary(updateEmployeeDetails.getSalary());
		existingEmployee.setDepartment(updateEmployeeDetails.getDepartment());
		
		//save the updated employee data
		return employeeRepository.save(existingEmployee);
	}

	
		
		//Update the specific data
		public Employee patchEmployeeById(Integer id, Map<String,Object> partialEmployee) {
			

		    // Get existing employee
			Optional<Employee> optionalEmployee=employeeRepository.findById(id);
			Employee existingEmployee=optionalEmployee.orElseThrow(()->new EmployeeNotFoundException("The Employee is not found"+id));
			
			//Update the employee
			partialEmployee.forEach((k,v)->{
				switch(k)
				{
				case "name":existingEmployee.setName((String)v);
							break;
				case "gender":existingEmployee.setGender((String)v);
							  break;
				case "salary":existingEmployee.setSalary((Double)v);
							  break;
				case "department":existingEmployee.setDepartment((String)v);
								 break;
				default:throw new IllegalArgumentException("The argument is not avaliable");
				}
			});

		    // Save and return updated employee
		    return employeeRepository.save(existingEmployee);
		}

		
		public List<Employee> saveEmployeeDate(List<Employee> employee) {
			List<Employee> employees=employeeRepository.saveAll(employee);
			return employees;
		}

		
		public long getCount() {
			long count=employeeRepository.count();
			return count;
		}

		
		public void deleteEmployeeData() {
			employeeRepository.deleteAll();
			
		}

		
	   

	
}
