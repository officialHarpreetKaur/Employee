package com.harpreet.employee_mgmt_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeMgmtServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeMgmtServiceApplication.class, args);

		System.out.println("Employee Management Service started successfully!");
	}

}
