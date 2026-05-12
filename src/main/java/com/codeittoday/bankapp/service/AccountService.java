package com.codeittoday.bankapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.codeittoday.bankapp.dto.AccountDetailsResponse;
import com.codeittoday.bankapp.dto.AccountRequest;
import com.codeittoday.bankapp.dto.AccountResponse;
import com.codeittoday.bankapp.dto.BalanceResponse;
import com.codeittoday.bankapp.entity.Account;
import com.codeittoday.bankapp.entity.AccountStatus;
import com.codeittoday.bankapp.exception.AccountNotFoundException;
import com.codeittoday.bankapp.exception.UserNotFoundException;
import com.codeittoday.bankapp.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

	private final AccountRepository accountRepository;
	private final AuthService authService;
	public AccountResponse createAccount(AccountRequest request, Long id) {
		
		if(!authService.isValidUser(id))
			throw new UserNotFoundException("User is not valid");
		String accountNumber = "ACC" + System.currentTimeMillis();
		Account account = new Account(accountNumber,request.getAccountType(),request.getInitialBalance(),AccountStatus.ACTIVE,LocalDateTime.now(),authService.getUserById(id).get());
		// TODO Auto-generated method stub
		accountRepository.save(account);
		AccountResponse response = new AccountResponse("Account Created Successfully",accountNumber);
		return response;
	}
	
	public List<AccountDetailsResponse> getAccountsByUserId(Long userId) {

	    if (!accountRepository.existsByUserId(userId)) {
	        throw new UserNotFoundException("No accounts found for user");
	    }

	    List<Account> accounts = accountRepository.findByUserId(userId);

	    return accounts.stream()
	            .map(account -> new AccountDetailsResponse(
	                    account.getAccountNumber(),
	                    account.getAccountType(),
	                    account.getBalance(),
	                    account.getStatus().name(),
	                    account.getCreatedAt(),
	                    account.getUser().getId(),
	                    account.getUser().getEmail()
	            ))
	            .toList();
	}

	public BalanceResponse getBalance(String accountNumber) throws AccountNotFoundException {

	    Account account = accountRepository.findByAccountNumber(accountNumber)
	            .orElseThrow(() -> new AccountNotFoundException("Account not found"));

	    return new BalanceResponse(
	            account.getAccountNumber(),
	            account.getBalance()
	    );
	}
}