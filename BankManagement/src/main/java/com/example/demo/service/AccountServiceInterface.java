package com.example.demo.service;

public interface AccountServiceInterface {

	public void readUserNamePassword();
	
	public void validatingUserNamePassword(String accountNo,String password);
	
	public String getBalance();

	}
