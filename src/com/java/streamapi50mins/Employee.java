package com.java.streamapi50mins;

public class Employee {
	private String name;
	private Integer empId;
	private String city;
	private String designation;
	
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, Integer empId, String city, String designation) {
		super();
		this.name = name;
		this.empId = empId;
		this.city = city;
		this.designation = designation;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", empId=" + empId + ", city=" + city + ", designation=" + designation + "]";
	}
	
	

}
