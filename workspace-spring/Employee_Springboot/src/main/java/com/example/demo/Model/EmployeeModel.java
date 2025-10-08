package com.example.demo.Model;
import jakarta.persistence.*;

@Entity(name = "t_employee")
public class EmployeeModel {

	@Id
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
   // @NotNull // Bean Validation annotation for application-level validation
   //   @Column(nullable = false) // JPA annotation for database schema generation
	@Column(name = "employeeid")
	private Long  id;
	@Column(name = "employeename")
	private String name;
	@Column(name = "salary")
	private int salary;

	@Column(name = "deptid")
	private int  departmentid;
	
	
	
	public int getDepartmentid() {
		return departmentid;
	}
	public void setDepartmentid(int departmentid) {
		this.departmentid = departmentid;
	}

	
	
	
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}



	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}



