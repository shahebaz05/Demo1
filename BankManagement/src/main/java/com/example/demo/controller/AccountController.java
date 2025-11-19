package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.AccountFactory;
import com.example.demo.service.AccountServiceInterface;

@RestController
public class AccountController {

	@PostMapping("balance/{bankType}/{accountNo}/{password}")
	public String getBalance(@PathVariable String bankType, 
			@PathVariable String accountNo,
			@PathVariable String password) {
		
		AccountServiceInterface asi = AccountFactory.fetchedBalance
				(bankType, accountNo, password);
		asi.readUserNamePassword();
		asi.validatingUserNamePassword(accountNo,password);
		return asi.getBalance()+"Hello jhafbafb";

	}
}
