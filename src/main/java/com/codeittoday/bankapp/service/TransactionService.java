package com.codeittoday.bankapp.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.codeittoday.bankapp.dto.TransactionDetailsResponse;
import com.codeittoday.bankapp.dto.TransactionRequest;
import com.codeittoday.bankapp.dto.TransactionResponse;
import com.codeittoday.bankapp.entity.Account;
import com.codeittoday.bankapp.entity.Transaction;
import com.codeittoday.bankapp.entity.TransferStatus;
import com.codeittoday.bankapp.exception.InvalidAccountException;
import com.codeittoday.bankapp.exception.UserNotFoundException;
import com.codeittoday.bankapp.repository.AccountRepository;
import com.codeittoday.bankapp.repository.TransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {

	private final TransactionRepository transactionRepository;
	private final AccountRepository accountRepository;

	@Transactional
	public TransactionResponse initiateTransaction(TransactionRequest request) throws InvalidAccountException {
		// validate User
		String senderAccountNumber = request.getSenderAccountNumber();

		String receiverAccountNumber = request.getRecieverAccountNumber();

		Account senderAccount = accountRepository.findByAccountNumber(senderAccountNumber)
				.orElseThrow(() -> new UserNotFoundException("Sender account not found"));

		Account receiverAccount = accountRepository.findByAccountNumber(receiverAccountNumber)
				.orElseThrow(() -> new UserNotFoundException("Receiver account not found"));
		
		if(!senderAccount.getStatus().name().equals("ACTIVE")) {
			 throw new InvalidAccountException("Sender account is not active");
		}
		
		if(!receiverAccount.getStatus().name().equals("ACTIVE")) {
			 throw new InvalidAccountException("Reciever account is not active");
		}


		BigDecimal amount = request.getAmount();

		if (senderAccount.getBalance().compareTo(amount) < 0) {

			throw new RuntimeException("Insufficient balance");
		}

		senderAccount.setBalance(senderAccount.getBalance().subtract(amount));

		receiverAccount.setBalance(receiverAccount.getBalance().add(amount));

		accountRepository.save(senderAccount);

		accountRepository.save(receiverAccount);

		Transaction transaction = new Transaction();
		transaction.setSenderAccount(senderAccount);
		transaction.setRecieverAccount(receiverAccount);
		transaction.setAmount(amount);
		transaction.setStatus(TransferStatus.SUCCESS);
		transaction.setCreatedAt(LocalDateTime.now());
		transactionRepository.save(transaction);

		return new TransactionResponse(transaction.getStatus().name(), "Transaction Successful");
	}

	public List<TransactionDetailsResponse> fetchAllTransactions(String accountNumber) {
		List<Transaction> transaction = transactionRepository.findBySenderAccount_AccountNumber(accountNumber);

		return transaction.stream()
				.map(trans -> new TransactionDetailsResponse(
						trans.getId(), 
						trans.getSenderAccount().getAccountNumber(),
						trans.getRecieverAccount().getAccountNumber(), 
						trans.getAmount(), 
						trans.getStatus(),
						trans.getCreatedAt()))
				.toList();
	}

}
