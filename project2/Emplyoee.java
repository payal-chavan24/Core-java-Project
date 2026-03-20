package com.project2;

public class Emplyoee {
	int empId;
	String name;
	double salary;

	public Emplyoee(int empId, String name, double salary) {
		this.empId = empId;
		this.name = name;
		this.salary = salary;
		

	}

	@Override
	public String toString() {
		return "Student [empId=" + empId + ", name=" + name + ", salary=" + salary + "]";
	}
}
