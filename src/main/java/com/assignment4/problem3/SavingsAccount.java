package com.assignment4.problem3;

class SavingsAccount extends Account{
	SavingsAccount(String accountNumber, double balance){
		super(accountNumber,balance);
	}
	@Override
	double calculateInterest() {
		return balance*0.04;
	}
}