package com.assignment4.problem02;

class Car implements Rentable{
	String brand;
	int dailyRate = 1000;
	Car(String brand) {
		this.brand = brand;
	}
	@Override
	public void calculateRent(int days) {
			int price = days*dailyRate;
			System.out.println("Total Car rent for "+days+" days : "+price);
	}
	@Override
	public void displayDetails() {
		System.out.println("Car Brand: "+brand);
	}
}