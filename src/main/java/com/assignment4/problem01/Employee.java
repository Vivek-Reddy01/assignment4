package com.assignment4.problem01;

public class Employee {
	String name;
	double salary;
	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	double calculateBonus() {
		return salary*0.05;
	}
	void displayDetails() {
		System.out.println("Name : "+name);
		System.out.println("Salary : "+salary);
		System.out.println("Bonus :S"+calculateBonus());
		System.out.println();
	}

}
