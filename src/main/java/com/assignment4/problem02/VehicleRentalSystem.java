package com.assignment4.problem02;

import java.util.Scanner;

public class VehicleRentalSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Car Brand :");
		String carBrand = sc.next();
		System.out.println("Enter no.of days for car rentals :");
		int noOfDays = sc.nextInt();
		System.out.println("Enter Bike Brand :");
		String bikeBrand = sc.next();
		System.out.println("Enter no.of days for bike rentals :");
		int noOfDay = sc.nextInt();
		
		Car c = new Car(carBrand);
		c.displayDetails();
		c.calculateRent(noOfDays);
		System.out.println("..................................");
	
		Bike b = new Bike(bikeBrand);
		b.displayDetails();
		b.calculateRent(noOfDay);
	}

}
