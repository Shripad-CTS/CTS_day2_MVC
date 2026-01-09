package com.cts.Employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cts.Employee.service.EmployeeService;

@Controller
public class EmployeeController {
	@Autowired
    private EmployeeService employeeService;
	
	@GetMapping("/employees")
	public String showAll(Model model){
		model.addAttribute("empList",employeeService.getEmployees());
		return "employees";
	}
	
	@GetMapping("/hello")
	public String hello() {
		return "hello";
	}

}
