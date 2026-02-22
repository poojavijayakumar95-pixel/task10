package com.example.employee.model;


	

	import org.springframework.data.annotation.Id;
	import org.springframework.data.mongodb.core.mapping.Document;

	@Document(collection = "employees")
	public class Employee {

	    @Id
	    private String id;
	    private String employeeName;
	    private String employeeEmail;
	    private String location;

	    public Employee() {}

	    public Employee(String id, String employeeName, String employeeEmail, String location) {
	        this.id = id;
	        this.employeeName = employeeName;
	        this.employeeEmail = employeeEmail;
	        this.location = location;
	    }
	    public String getId() {
	        return id;
	    }

	    public void setId(String id) {
	        this.id = id;
	    }

	    public String getEmployeeName() {
	        return employeeName;
	    }

	    public void setEmployeeName(String employeeName) {
	        this.employeeName = employeeName;
	    }

	    public String getEmployeeEmail() {
	        return employeeEmail;
	    }

	    public void setEmployeeEmail(String employeeEmail) {
	        this.employeeEmail = employeeEmail;
	    }

	    public String getLocation() {
	        return location;
	    }

	    public void setLocation(String location) {
	        this.location = location;
	    }

	    // Getters and Setters
	}


