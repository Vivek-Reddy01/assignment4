package com.assignment4.problem3;

class CurrentAccount extends Account{
	CurrentAccount(String accountNumber, double balance){
		super(accountNumber,balance);
	}
	@Override
	double calculateInterest() {
		return 0.0;
	}
}