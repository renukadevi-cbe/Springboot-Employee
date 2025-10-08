package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import com.example.demo.Model.EmployeeModel;
import com.example.demo.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {
	private EmployeeRepository employeeRepository;
	
		public EmployeeService(EmployeeRepository employeeRepository)
		{
			this.employeeRepository=employeeRepository;

		}

		public List<EmployeeModel> findAllEmployees()
		{
			return employeeRepository.findAll();
		}
		
		public EmployeeModel saveEmployee(EmployeeModel employee)
		{
			System.out.println("Received Employee: " + employee.getName() + ", " + employee.getId()+"," +employee.getDepartmentid());
		    
			return employeeRepository.saveAndFlush(employee);
		}
		
		public Optional<EmployeeModel> findEmployeeById(Long id)
		{
			//System.out.println(" Employee Id: " + id);
			return employeeRepository.findById(id);
		}

		public List<EmployeeModel> findEmployeesBelowBaseSalary(int salary)
		{
		//System.out.println(" Employee Id: " + id);
		return employeeRepository.findEmployeesBySalary(salary);
	    }

	
}
