package com.example.demo.Repository;

import java.util.List;
import com.example.demo.Model.EmployeeModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class EmployeeRepositoryCustomImp implements EmployeeRepositoryCustom
{

@PersistenceContext
private EntityManager entityManager;
@Override
	public List<EmployeeModel> findEmployeesBySalary(int salary) 
	{
		return entityManager.createQuery("SELECT e FROM t_employee e WHERE salary>"+ salary, EmployeeModel.class).getResultList();
    }
	 
}