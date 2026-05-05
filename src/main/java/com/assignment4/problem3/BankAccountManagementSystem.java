package com.assignment4.problem3;

import java.util.Scanner;

public class BankAccountManagementSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter savings account balance :");
		double savingBalance = sc.nextDouble();
		System.out.println("Enter current account balance :");
		double currentBalance = sc.nextDouble();
		
		SavingsAccount s1 = new SavingsAccount("ACC101",savingBalance);
		System.out.println("Account Number: " + s1.accountNumber);
		System.out.println("Savings Account Interest "+s1.calculateInterest());
System.out.println();
		CurrentAccount c1 = new CurrentAccount("ACC102",currentBalance);
		System.out.println("Account Number: " + c1.accountNumber);
		System.out.println("Current Account Interest "+c1.calculateInterest());

	}
}
