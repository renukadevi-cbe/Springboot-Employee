package com.example.demo.Repository;

import java.util.List;
import com.example.demo.Model.EmployeeModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

public class EmployeeRepositoryCustomImpl implements EmployeeRepositoryCustom
{

@PersistenceContext
private EntityManager entityManager;
@Override
	public List<EmployeeModel> findEmployeesBySalary(int salary) 
	{
	//System.out.println("SELECT e FROM public.t_employee e WHERE CAST(e.salary AS INTEGER)>"+ salary);
		return entityManager.createQuery("SELECT e FROM t_employee e WHERE CAST(e.salary AS INTEGER)>"+ salary, EmployeeModel.class).getResultList();
    }
	 
}