package com.assignment4.problem01;

class Manager extends Employee{
	Manager(String name, double salary) {
		super(name, salary);
	}
	@Override
	double calculateBonus() {
		return salary*0.1;
	}
}