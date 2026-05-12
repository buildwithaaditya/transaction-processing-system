package com.codeittoday.bankapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeittoday.bankapp.dto.TransactionDetailsResponse;
import com.codeittoday.bankapp.dto.TransactionRequest;
import com.codeittoday.bankapp.dto.TransactionResponse;
import com.codeittoday.bankapp.exception.InvalidAccountException;
import com.codeittoday.bankapp.exception.InvalidAmountException;
import com.codeittoday.bankapp.service.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class TransactionsController {

	private final TransactionService transactionService;
	
	@PostMapping("/transfer")
	public ResponseEntity<TransactionResponse> doTransaction(@RequestBody TransactionRequest request) throws InvalidAccountException, InvalidAmountException{
		TransactionResponse response= transactionService.initiateTransaction(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/accounts/{accountNumber}/transfers")
	public ResponseEntity<List<TransactionDetailsResponse>> getAllTransactions(@PathVariable String accountNumber){
		List<TransactionDetailsResponse> response= transactionService.fetchAllTransactions(accountNumber);
		return ResponseEntity.ok(response);
	}
}
