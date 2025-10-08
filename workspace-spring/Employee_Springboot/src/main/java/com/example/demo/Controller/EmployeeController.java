package com.example.demo.Controller;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.EmployeeModel;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
private EmployeeService employeeService;
	
public EmployeeController(EmployeeService employeeService)
{
	this.employeeService=employeeService;

}

@GetMapping("/All")
public List<EmployeeModel> getAllEmployees()
{
	return employeeService.findAllEmployees();
}

@PostMapping("/Create")
public EmployeeModel createEmployee(@RequestBody EmployeeModel employee)
{
	System.out.println("Received Employee: " + employee.getName() + ", " + employee.getId()+"," +employee.getDepartmentid());
    //System.out.println("Received Employee: " + employee.getName() + ", " + employee.getId());
    
	return employeeService.saveEmployee(employee);
}

@GetMapping("/{id}")
public Optional<EmployeeModel> getEmployeeById(@PathVariable Long id)
{
	//System.out.println(" Employee Id: " + id);
	return employeeService.findEmployeeById(id);
}


@GetMapping("/SearchEmployeeSalary/{salary}")
public List<EmployeeModel> getEmployeeBySalary(@PathVariable int salary)
{
return employeeService.findEmployeesBelowBaseSalary(salary);
}


}
