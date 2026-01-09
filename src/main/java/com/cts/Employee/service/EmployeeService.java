package com.cts.Employee.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.Employee.Model.Employee;

@Service
public class EmployeeService {
	List<Employee> empList;
	public EmployeeService() {
		super();
		empList= new ArrayList<Employee>();
		empList.add(new Employee(101, "Ravi Kumar", "IT", "Software Engineer", 65000, "Bangalore"));
		empList.add(new Employee(102, "Anita Sharma", "HR", "HR Manager", 58000, "Delhi"));
		empList.add(new Employee(103, "Vikram Singh", "Finance", "Accountant", 52000, "Mumbai"));
		empList.add(new Employee(104, "Neha Patel", "Sales", "Sales Executive", 48000, "Ahmedabad"));
		empList.add(new Employee(105, "Amit Verma", "IT", "Senior Developer", 75000, "Hyderabad"));
		empList.add(new Employee(106, "Pooja Mehta", "Admin", "Office Administrator", 45000, "Pune"));
		empList.add(new Employee(107, "Rahul Das", "Support", "Technical Support", 42000, "Kolkata"));
		empList.add(new Employee(108, "Sneha Iyer", "Marketing", "Marketing Analyst", 50000, "Chennai"));
		empList.add(new Employee(109, "Karan Malhotra", "Finance", "Finance Manager", 82000, "Gurgaon"));
		empList.add(new Employee(110, "Priya Nair", "HR", "Recruiter", 47000, "Trivandrum"));
	}
	
	public List<Employee> getEmployees(){
		return empList;
	}
	
}
