package com.sathya.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sathya.restapi.models.Employee;
@Repository 
public interface EmployeeRepository extends JpaRepository<Employee,Integer>
{
	

}
