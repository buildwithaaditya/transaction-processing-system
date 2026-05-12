package com.codeittoday.bankapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeittoday.bankapp.dto.AccountDetailsResponse;
import com.codeittoday.bankapp.dto.AccountRequest;
import com.codeittoday.bankapp.dto.AccountResponse;
import com.codeittoday.bankapp.dto.BalanceResponse;
import com.codeittoday.bankapp.exception.AccountNotFoundException;
import com.codeittoday.bankapp.service.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AccountController {

	private final AccountService accountService;
	@PostMapping("/users/{id}/account")
	public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest request,@PathVariable Long id){
		
		AccountResponse response = accountService.createAccount(request,id);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/users/{id}/account")
	public List<AccountDetailsResponse> getAccountDetails(@PathVariable Long id){
		List<AccountDetailsResponse> response = accountService.getAccountsByUserId(id);
		return response;
	}
	
	@GetMapping("/accounts/{accountNumber}/balance")
	public ResponseEntity<BalanceResponse> getAccountBalance(@PathVariable String accountNumber) throws AccountNotFoundException{
		BalanceResponse response = accountService.getBalance(accountNumber);
		return ResponseEntity.ok(response);
	}
}
