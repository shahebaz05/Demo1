package com.example.demo.service;

public class CurrentAccountService implements AccountServiceInterface {

	@Override
	public void readUserNamePassword() {
		System.out.println("Reading user name and password");
	}

	@Override
	public void validatingUserNamePassword(String accountNo,String password) {
		if("shaikh".equals(password) || "1234".equals(accountNo))
		{
		System.out.println("validating user name and password..");
		}
		else {
			System.out.println("Please enter correct accountNot and password");
		}
	}

	@Override
	public String getBalance() {
		System.out.println("Current account Balnace fetched.");
		return "Your Current account Balance is =" + 100000;
	}

}
