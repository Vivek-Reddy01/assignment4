package com.assignment4.problem02;

class Bike implements Rentable{
	String brand;
	int dailyRate = 400;
	Bike(String brand) {
		this.brand = brand;
	}

	@Override
	public void calculateRent(int days) {
		int price = days*dailyRate;
		System.out.println("Total Bike rent for "+days+" days: "+price);	
	}

	@Override
	public void displayDetails() {
		System.out.println("Bike Brand: "+brand);		
	}	
}