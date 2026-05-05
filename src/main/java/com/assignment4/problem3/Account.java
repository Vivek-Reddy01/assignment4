package com.assignment4.problem3;

abstract class Account{
	String accountNumber;
	double balance;
	public Account(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
		}
	}
	abstract double calculateInterest();
}