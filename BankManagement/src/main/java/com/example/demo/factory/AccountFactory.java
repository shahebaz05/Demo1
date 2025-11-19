package com.example.demo.factory;

import com.example.demo.service.AccountServiceInterface;
import com.example.demo.service.CurrentAccountService;
import com.example.demo.service.SavingAccountService;

public class AccountFactory {

	public static AccountServiceInterface fetchedBalance
	(String bankType, String accountNo, String password) {

		if ("savingaccount".equals(bankType)) {
			return new SavingAccountService();

		}
		if ("currentaccount".equals(bankType)) {
			return new CurrentAccountService();
		}

		return null;
	}

}     