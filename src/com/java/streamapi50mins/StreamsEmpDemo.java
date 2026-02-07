package com.java.streamapi50mins;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamsEmpDemo {
	public static void main(String[] args) {
	List<Employee> employees=	Arrays.asList(new Employee("Raju",1,"Bengaluru","Manager"),new Employee("Rehman",2,"chennai","Managalore"),new Employee("Mani",3,"ooty","lead"),new Employee("lakshmi",2,"ooty","lucknow"),new Employee("gokul",4,"gurugram","asst manager"));
	
	List<String> names= employees.stream().filter(employee->employee.getCity().equals("Bengaluru")).filter(employee->employee.getDesignation().equals("Manager"))
	.map(empl->empl.getName()).sorted().limit(3) //list<String>
//	.forEach(emp->System.out.println(emp));
	.toList();
	
	names.forEach(str->System.out.println(str));
	
	employees.stream().filter(employee->employee.getCity().equals("chennai")).forEach(emp->System.out.println(emp));
	Optional<Employee> empopt=employees.stream().filter(employee->employee.getCity().equals("ooty")).findFirst();
	
	if(empopt.isPresent()) {
	Employee emp1 = empopt.get();
	System.out.println(emp1);
	}
	}

}
