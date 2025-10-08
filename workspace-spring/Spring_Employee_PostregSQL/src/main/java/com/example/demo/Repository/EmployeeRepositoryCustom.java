package com.example.demo.Repository;

import java.util.List;

import com.example.demo.Model.EmployeeModel;

public interface EmployeeRepositoryCustom {
	
	
	    List<EmployeeModel> findEmployeesBySalary(int salary);
	

}
