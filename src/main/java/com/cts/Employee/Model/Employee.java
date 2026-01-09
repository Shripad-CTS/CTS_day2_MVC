package com.cts.Employee.Model;

public class Employee {

	private int id;
	private String name;
	private String department;
	private String designation;
	private double salary;
	private String address;
	
	public Employee(int id, String name, String department, String designation, double salary, String address) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.salary = salary;
		this.address = address;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public String getDesignation() {
		return designation;
	}

	public double getSalary() {
		return salary;
	}

	public String getAddress() {
		return address;
	}
	
	
	
}
