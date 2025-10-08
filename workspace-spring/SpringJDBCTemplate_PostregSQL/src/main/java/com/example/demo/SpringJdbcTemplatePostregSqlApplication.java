package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class SpringJdbcTemplatePostregSqlApplication implements CommandLineRunner{

	@Autowired
	private JdbcTemplate jdbctemplate;
	public static void main(String[] args) {
		SpringApplication.run(SpringJdbcTemplatePostregSqlApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		String query="INSERT INTO public.t_employee(\n"
				+ "	employeeid, employeename, deptid)\n"
				+ "	VALUES ("+6+",'Ramya'," +1+")";
	//	int rowCount=jdbctemplate.update(query);
	//	if(rowCount>0)
		//System.out.println("A new row is successfully inserted");
		
	}

}
