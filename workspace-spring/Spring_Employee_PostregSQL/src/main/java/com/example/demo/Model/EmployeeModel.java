package com.example.demo.Model;
import jakarta.persistence.*;

@Entity
@Table(name = "t_employee")
public class EmployeeModel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
   // @NotNull // Bean Validation annotation for application-level validation
   //   @Column(nullable = false) // JPA annotation for database schema generation
	@Column(name = "employeeid")
	private Long  id;
	@Column(name = "employeename")
	private String name;
	@Column(name = "salary")
	private String salary;
	@Column(name = "email")
	private String email;
	public Long getDepartmentid() {
		return departmentid;
	}
	public void setDepartmentid(Long departmentid) {
		this.departmentid = departmentid;
	}
	@Column(name = "deptid")
	private Long  departmentid;
	@Column(name = "deptname")
	private String departmentname;
	
	
	public String getSalary() {
		return salary;
	}
	public void setSalary(String salary) {
		this.salary = salary;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDepartmentname() {
		return departmentname;
	}
	public void setDepartmentname(String departmentname) {
		this.departmentname = departmentname;
	}

	//private Long deptId;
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



